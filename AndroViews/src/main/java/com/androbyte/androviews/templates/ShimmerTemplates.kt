package com.androbyte.androviews.templates

import android.graphics.Color
import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.ShimmerLayoutScope
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.setBackground
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.shimmer.AndroViewShimmerLayout

fun AndroViewScope.ShimmerLayout(
    modifier: AndroViewShimmerLayout.()->Unit = {},
    content: ShimmerLayoutScope.()->Unit = {}
): AndroViewShimmerLayout{
    val view = ConstraintLayout(context)
    val temp = AndroViewShimmerLayout(view)
    androView.addAndroView(temp)
    temp.setBackground(theme.shimmer.backgroundColor).setSize(LayParams.MatchParent).elevation(100F)
    temp.modifier()
    ShimmerLayoutScope(temp,theme).content()
    return temp
}