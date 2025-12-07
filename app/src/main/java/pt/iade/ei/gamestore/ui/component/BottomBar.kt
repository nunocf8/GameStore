package pt.iade.ei.gamestore.ui.component

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.R
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme

@Composable
fun BottomBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = { /* ... */ },
            icon = { Icon(Icons.Filled.Star, contentDescription = "Featured") },
            label = { Text("Featured") }
        )


        NavigationBarItem(
            selected = false,
            onClick = { /* ... */ },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.history),
                    contentDescription = "History",
                    modifier = Modifier.size(24.dp)
                )
            },
            label = { Text("History") }
        )


        NavigationBarItem(
            selected = false,
            onClick = { /* ... */ },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            label = { Text("Profile") }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun BottomBarPreview() {
    GameStoreTheme {
        BottomBar()
    }
}