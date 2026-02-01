package com.rlt.onescalp.controls

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.content.res.ResourcesCompat
import com.rlt.onescalp.R

class CEditText @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.editTextStyle
) : AppCompatEditText(context, attrs, defStyleAttr) {

    init {
        // Correct usage of R.styleable.CEditText
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.CEditText)
        try {
            // Corrected: Use underscore (_) instead of dot (.)
            val fontTypeValue = typedArray.getInt(R.styleable.CEditText_fontType, 2)
            applyManropeFont(fontTypeValue)
        } finally {
            typedArray.recycle() // Always recycle to avoid memory leaks
        }

    }

    private fun applyManropeFont(type: Int) {
        val fontRes = when (type) {
            0 -> R.font.manrope_extralight
            1 -> R.font.manrope_light
            2 -> R.font.manrope_regular
            3 -> R.font.manrope_medium
            4 -> R.font.manrope_semibold
            5 -> R.font.manrope_bold
            else -> R.font.manrope_regular
        }
        typeface = ResourcesCompat.getFont(context, fontRes)
    }
}