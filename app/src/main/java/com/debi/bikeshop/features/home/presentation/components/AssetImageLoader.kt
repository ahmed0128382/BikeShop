package com.debi.bikeshop.features.home.presentation.components // Adjust to match your exact package

import android.graphics.BitmapFactory
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import java.io.IOException

/**
 * A helper composable that loads an unmanaged PNG or JPG image asset
 * from the app's asset folder and converts it directly into a Compose ImageBitmap.
 */
@Composable
fun rememberAssetImagePainter(assetFileName: String): ImageBitmap? {
    val context = LocalContext.current
    return remember(assetFileName) {
        try {
            context.assets.open(assetFileName).use { inputStream ->
                BitmapFactory.decodeStream(inputStream)?.asImageBitmap()
            }
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }
}