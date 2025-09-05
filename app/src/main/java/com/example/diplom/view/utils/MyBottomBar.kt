package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.diplom.R
import com.example.diplom.ui.theme.DIPLOMTheme

@Composable
fun MyBottomBar(
    goToProfile: () -> Unit,
    goToLost: () -> Unit,
    goToFound: () -> Unit,
    goToChats: () -> Unit,
) {
    BottomAppBar(
        modifier = Modifier.height(bottomBarHeight),
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            MyBottomBarItem(
                text = stringResource(id = R.string.bottom_profile),
                onClick = goToProfile
            )
            MyBottomBarDivider()
            MyBottomBarItem(
                text = stringResource(id = R.string.bottom_lost),
                onClick = goToLost
            )
            MyBottomBarDivider()
            MyBottomBarItem(
                text = stringResource(id = R.string.bottom_found),
                onClick = goToFound
            )
            MyBottomBarDivider()
            MyBottomBarItem(
                text = stringResource(id = R.string.bottom_chats),
                onClick = goToChats
            )
        }
    }
}

@Composable
fun MyBottomBarItem(
    text: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .size(bottomBarItemWidth)
            .padding(thinContentPadding)
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun MyBottomBarDivider(){
    VerticalDivider(
        Modifier
            .fillMaxHeight()
            .padding(vertical = thinContentPadding)
            .clip(CircleShape),
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
        thickness = 2.dp
    )
}

@Preview
@Composable
fun MyBottomBarPreview() {
    DIPLOMTheme {
        MyBottomBar(goToProfile = {}, goToLost = {}, goToFound = {}) {}
    }
}