package pt.iade.ei.gamestore.controller

import android.content.Context
import androidx.compose.runtime.Composable


object DrawableUtils {
    @Composable
    fun convertToId(imageName: String, context: Context): Int {
        if (imageName.startsWith("R.drawable.")) {
            val resourceName = imageName.substringAfter("R.drawable.")
            return context.resources.getIdentifier(
                resourceName.lowercase().replace('-', '_'),
                "drawable",
                context.packageName
            )
        }
        return 0
    }
}


@Composable
fun String.toDrawableId(context: Context): Int {
    return DrawableUtils.convertToId(this, context)
}