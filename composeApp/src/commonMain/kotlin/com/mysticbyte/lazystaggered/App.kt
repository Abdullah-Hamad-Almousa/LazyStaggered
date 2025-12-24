package com.mysticbyte.lazystaggered

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.random.Random

@Composable
@Preview
fun App() {

    val items = (10..100).map {
        ListItem(
            height = Random.nextInt(100, 300).dp,
            color = Color(Random.nextLong(0xFFFFFFFF)).copy(1f)
        )
    }

    Box(
        modifier = Modifier
            .background(Color(0xFF353535))
            .padding(20.dp)
    ){

        LazyVerticalStaggeredGrid(
            StaggeredGridCells.Fixed(2), //Adaptive(50.dp) this make grid on size
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalItemSpacing = 10.dp
        ) {

            items(items) { item ->
                RandomColorBox(item)
            }

        }

        Column(
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Text(
                IdTextApp.idTextApp,
                fontSize = 12.sp,
                color = Color.White,
                modifier = Modifier.padding(6.dp),
                textDecoration = TextDecoration.Underline
            )

        }

    }

}