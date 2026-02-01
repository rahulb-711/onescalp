package com.rlt.onescalp.controls

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.res.ResourcesCompat
import com.rlt.onescalp.R

class CTextview @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.textViewStyle
) : AppCompatTextView(context, attrs, defStyleAttr) {

    init {
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.CTextview)
        try {
            val fontTypeValue = typedArray.getInt(R.styleable.CTextview_fontType, 2)
            applyManrope(fontTypeValue)
        } finally {
            typedArray.recycle()
        }
    }

    private fun applyManrope(type: Int) {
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