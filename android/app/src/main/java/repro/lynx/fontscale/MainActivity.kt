package repro.lynx.fontscale

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.lynx.tasm.LynxColorScheme
import com.lynx.tasm.LynxView
import com.lynx.tasm.LynxViewBuilder

private const val BUNDLE = "main.lynx.bundle"
private const val HOST_FONT_SCALE = 0.88f
private const val CHANGED_FONT_SCALE = 1.2f

class MainActivity : Activity() {
    private lateinit var root: LinearLayout
    private lateinit var status: TextView
    private var lynxView: LynxView? = null
    private var alsoSetBuilderFontScale = false
    private var loadCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        status = TextView(this).apply { setPadding(24, 120, 24, 8) }
        root.addView(status)
        root.addView(button("1. Load the template again into the same LynxView") { load() })
        root.addView(button("2. Call updateFontScale($HOST_FONT_SCALE) again") {
            lynxView?.updateFontScale(HOST_FONT_SCALE)
            render("updateFontScale($HOST_FONT_SCALE) called again")
        })
        root.addView(button("3. Recreate the view, toggling builder.setFontScale($HOST_FONT_SCALE)") {
            alsoSetBuilderFontScale = !alsoSetBuilderFontScale
            createLynxView()
        })
        root.addView(button("4. Call updateFontScale($CHANGED_FONT_SCALE), like a later text size change") {
            lynxView?.updateFontScale(CHANGED_FONT_SCALE)
            render("updateFontScale($CHANGED_FONT_SCALE) called")
        })
        root.addView(button("5. Call updateColorScheme(DARK)") {
            lynxView?.updateColorScheme(LynxColorScheme.DARK)
            render("updateColorScheme(DARK) called")
        })
        setContentView(root)
        createLynxView()
    }

    private fun createLynxView() {
        lynxView?.let {
            root.removeView(it)
            it.destroy()
        }
        val builder = LynxViewBuilder().setTemplateProvider(AssetTemplateProvider(this))
        if (alsoSetBuilderFontScale) builder.setFontScale(HOST_FONT_SCALE)
        val view = builder.build(this)
        view.updateFontScale(HOST_FONT_SCALE)
        root.addView(view, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
        lynxView = view
        loadCount = 0
        load()
    }

    private fun load() {
        lynxView?.renderTemplateUrl(BUNDLE, "")
        loadCount++
        render(if (loadCount == 1) "first load" else "loaded again into the same view")
    }

    private fun render(lastAction: String) {
        val builderValue = if (alsoSetBuilderFontScale) "$HOST_FONT_SCALE" else "not set (1.0)"
        status.text = "updateFontScale($HOST_FONT_SCALE) before first load\n" +
            "builder.setFontScale: $builderValue\n" +
            "loads into this view: $loadCount, last: $lastAction"
    }

    private fun button(label: String, onClick: () -> Unit) =
        Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { onClick() }
        }

    override fun onDestroy() {
        lynxView?.destroy()
        super.onDestroy()
    }
}
