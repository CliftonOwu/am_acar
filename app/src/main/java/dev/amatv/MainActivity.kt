package dev.amatv

import android.os.Bundle
import android.content.Intent
import android.view.MotionEvent
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import dev.amatv.ui.AmAtvApp
import kotlin.math.abs

class MainActivity : AppCompatActivity() {

    /**
     * A car head unit usually has neither a remote nor the system gesture bar,
     * so once you open an album there is no way back. This restores the phone
     * convention: start on the left edge, drag right.
     *
     * Deliberately narrow (24dp) and strict (horizontal displacement must be
     * three times the edge width and twice the vertical drift), so taps and
     * list scrolling that merely begin near the edge keep working.
     */
    private val edgeWidthPx by lazy { (24 * resources.displayMetrics.density).toInt() }
    private var edgeDownX = -1f
    private var edgeDownY = 0f
    private var edgeBackFired = false

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                edgeDownX = ev.x
                edgeDownY = ev.y
                edgeBackFired = false
            }
            MotionEvent.ACTION_MOVE -> {
                if (!edgeBackFired && edgeDownX >= 0f && edgeDownX <= edgeWidthPx.toFloat()) {
                    val dx = ev.x - edgeDownX
                    val dy = abs(ev.y - edgeDownY)
                    if (dx > edgeWidthPx * 3 && dx > dy * 2f) {
                        edgeBackFired = true
                        onBackPressedDispatcher.onBackPressed()
                        return true
                    }
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                edgeDownX = -1f
                edgeBackFired = false
            }
        }
        return super.dispatchTouchEvent(ev)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        setContent { AmAtvApp() }
    }
}
