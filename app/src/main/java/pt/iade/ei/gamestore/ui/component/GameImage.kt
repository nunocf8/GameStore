package pt.iade.ei.gamestore.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.controller.toDrawableId
import pt.iade.ei.gamestore.model.GameStoreDataSource
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme

@Composable
fun GameImage(
    imageUrl: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.Center
) {
    val context = LocalContext.current
    val drawableId = imageUrl.toDrawableId(context)

    if (drawableId != 0) {
        Image(
            painter = painterResource(id = drawableId),
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale,
            alignment = alignment
        )
    } else {

    }
}


@Preview(showBackground = true)
@Composable
fun GameImagePreview() {
    GameStoreTheme {
        GameImage(
            imageUrl = GameStoreDataSource.game1.headerImageUrl,
            contentDescription = "Imagem de Exemplo",
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(8.dp))
        )
    }
}