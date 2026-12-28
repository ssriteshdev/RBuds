package com.ssriteshdev.rbuds.ui

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.ssriteshdev.rbuds.R

/**
 * About: icon, name, version and tagline, and the license.
 */
class AboutActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeRes.select(this)
        super.onCreate(savedInstanceState)
        val p = ThemeRes.palette(this)
        val dp = { v: Float -> ThemeRes.dp(this, v) }
        val root = SettingRowFactory.screen(this)

        root.addView(ImageView(this).apply {
            setImageDrawable(ThemeRes.tint(this@AboutActivity, R.drawable.ic_launcher_foreground, ThemeRes.palette(this@AboutActivity).accent))
            background = ThemeRes.pill(this@AboutActivity, ThemeRes.palette(this@AboutActivity).card, 60f)
            layoutParams = LinearLayout.LayoutParams(dp(120f), dp(120f)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                topMargin = dp(12f)
            }
        })
        root.addView(TextView(this).apply {
            setText(R.string.app_name)
            textSize = 24f
            typeface = ThemeRes.headline(context)
            setTextColor(p.text)
            gravity = Gravity.CENTER
            setPadding(0, dp(10f), 0, 0)
        })
        root.addView(TextView(this).apply {
            text = getString(R.string.about_version, UpdateChecker.installed(this@AboutActivity))
            textSize = 14f
            setTextColor(p.textSecondary)
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            setText(R.string.about_tagline)
            textSize = 15f
            setTextColor(p.text)
            gravity = Gravity.CENTER
            setPadding(dp(8f), dp(14f), dp(8f), 0)
        })

        root.addView(SettingRowFactory.sectionLabel(this, R.string.about_license_title))
        root.addView(SettingRowFactory.card(this).apply {
            setPadding(dp(16f), dp(14f), dp(16f), dp(14f))
            addView(TextView(this@AboutActivity).apply {
                setText(R.string.about_license_body)
                textSize = 14f
                setTextColor(p.textSecondary)
                setLineSpacing(0f, 1.15f)
            })
        })

        root.addView(SettingRowFactory.card(this).apply {
            (layoutParams as LinearLayout.LayoutParams).topMargin = dp(SettingRowFactory.CARD_GAP)
            addView(SettingRowFactory.prefSwitch(this@AboutActivity, R.drawable.ic_dev_tools, R.string.settings_devtools_title,
                R.string.settings_devtools_sub, SettingsActivity.KEY_DEV_TOOLS_BUTTON, false))
        })

        setContentView(SettingRowFactory.page(root))
    }
}
