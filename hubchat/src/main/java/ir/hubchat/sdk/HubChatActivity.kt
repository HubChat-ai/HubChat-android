package ir.hubchat.sdk

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.widget.FrameLayout
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

/** Full-screen chat panel hosting the shared widget WebView. */
class HubChatActivity : AppCompatActivity() {
    private var fileCallback: ValueCallback<Array<Uri>>? = null
    private lateinit var container: FrameLayout

    private val closeRequest: () -> Unit = { finish() }

    private val fileChooser: (ValueCallback<Array<Uri>>, WebChromeClient.FileChooserParams) -> Boolean = { callback, params ->
        fileCallback?.onReceiveValue(null)
        fileCallback = callback
        runCatching { picker.launch(params.createIntent()); true }.getOrElse { fileCallback = null; false }
    }

    private val picker: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        fileCallback?.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result.resultCode, result.data))
        fileCallback = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        container = FrameLayout(this).apply { fitsSystemWindows = true }
        setContentView(container)

        val webView = HubChat.webView ?: return finish()
        (webView.parent as? ViewGroup)?.removeView(webView)
        container.addView(webView, FrameLayout.LayoutParams(-1, -1))

        HubChat.closeRequest = closeRequest
        HubChat.fileChooser = fileChooser
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = finish()
        })
        HubChat.opened()
    }

    override fun onDestroy() {
        fileCallback?.onReceiveValue(null)
        // A newer panel may already have taken over the shared WebView and these hooks.
        if (HubChat.closeRequest === closeRequest) {
            HubChat.closeRequest = null
            HubChat.fileChooser = null
            HubChat.closed()
        }
        container.removeAllViews()
        super.onDestroy()
    }
}
