package com.ethora.ui.component

import androidx.annotation.RawRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.LottieDynamicProperties
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun AppLottieLoader(
    @RawRes rawResId: Int,
    modifier: Modifier = Modifier,
    speed: Float = 1.0F,
    iterations: Int = LottieConstants.IterateForever,
    contentScale: ContentScale = ContentScale.Fit,
    dynamicProperties: LottieDynamicProperties? = null
) {
    val composition by rememberLottieComposition(spec = LottieCompositionSpec.RawRes(rawResId))

    LottieAnimation(
        composition = composition,
        modifier = modifier,
        speed = speed,
        iterations = iterations,
        dynamicProperties = dynamicProperties,
        contentScale = contentScale
    )
}