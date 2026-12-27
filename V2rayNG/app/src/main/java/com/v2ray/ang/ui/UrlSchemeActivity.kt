package com.v2ray.ang.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.lifecycleScope
import com.v2ray.ang.AppConfig
import com.v2ray.ang.R
import com.v2ray.ang.extension.toast
import com.v2ray.ang.extension.toastError
import com.v2ray.ang.handler.AngConfigManager
import com.v2ray.ang.ui.base.BaseComponentActivity
import com.v2ray.ang.ui.main.MainActivity
import com.v2ray.ang.util.LogUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URLDecoder

class UrlSchemeActivity : BaseComponentActivity() {

    // A deep link (or shared text) must never import silently: any website or
    // app can fire v2rayng://install-config, and an imported attacker config
    // could win the "fastest server" selection and carry the user's traffic.
    // The payload is held here until the user confirms in the dialog below.
    private var pendingImport by mutableStateOf<PendingImport?>(null)

    private data class PendingImport(val payload: String, val sourceLabel: String)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            intent.apply {
                if (action == Intent.ACTION_SEND) {
                    if ("text/plain" == type) {
                        intent.getStringExtra(Intent.EXTRA_TEXT)?.let {
                            parseUri(it, null)
                        }
                    }
                } else if (action == Intent.ACTION_VIEW) {
                    when (data?.host) {
                        "install-config", "install-sub" -> {
                            val uri: Uri? = intent.data
                            val shareUrl = uri?.getQueryParameter("url").orEmpty()
                            parseUri(shareUrl, uri?.fragment)
                        }

                        else -> {
                            toastError(R.string.toast_failure)
                        }
                    }
                }
            }

            if (pendingImport == null) {
                openMainAndFinish()
            }
        } catch (e: Exception) {
            LogUtil.e(AppConfig.TAG, "Error processing URL scheme", e)
            openMainAndFinish()
        }
    }

    @Composable
    override fun ScreenContent() {
        val pending = pendingImport ?: return
        AlertDialog(
            onDismissRequest = { cancelImport() },
            title = { Text(stringResource(R.string.import_confirm_title)) },
            text = { Text(stringResource(R.string.import_confirm_message, pending.sourceLabel)) },
            confirmButton = {
                TextButton(onClick = { confirmImport(pending) }) {
                    Text(stringResource(R.string.import_confirm_action))
                }
            },
            dismissButton = {
                TextButton(onClick = { cancelImport() }) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        )
    }

    private fun parseUri(uriString: String?, fragment: String?) {
        if (uriString.isNullOrEmpty()) {
            return
        }
        // Never log the payload itself: config URIs embed UUIDs/passwords.
        var decodedUrl = URLDecoder.decode(uriString, "UTF-8")
        val uri = Uri.parse(decodedUrl) ?: return
        if (uri.fragment.isNullOrEmpty() && !fragment.isNullOrEmpty()) {
            decodedUrl += "#${fragment}"
        }
        val sourceLabel = when {
            !uri.host.isNullOrEmpty() -> "${uri.scheme}://${uri.host}"
            !uri.scheme.isNullOrEmpty() -> uri.scheme.orEmpty()
            else -> getString(R.string.import_confirm_unknown_source)
        }
        LogUtil.i(AppConfig.TAG, "Import confirmation requested from $sourceLabel")
        pendingImport = PendingImport(decodedUrl, sourceLabel)
    }

    private fun confirmImport(pending: PendingImport) {
        pendingImport = null
        lifecycleScope.launch(Dispatchers.IO) {
            // append=true: the default group is the auto-refreshed built-in pool's
            // home — replacing its index (append=false) would wipe the whole pool
            // and every manually imported config in it.
            val (count, countSub) = AngConfigManager.importBatchConfig(pending.payload, "", true)
            withContext(Dispatchers.Main) {
                if (count + countSub > 0) {
                    toast(R.string.import_subscription_success)
                } else {
                    toast(R.string.import_subscription_failure)
                }
                openMainAndFinish()
            }
        }
    }

    private fun cancelImport() {
        pendingImport = null
        openMainAndFinish()
    }

    private fun openMainAndFinish() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
