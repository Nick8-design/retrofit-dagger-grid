
package com.example.marsphotos.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextFieldDefaults.contentPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.marsphotos.R
import com.example.marsphotos.ui.theme.MarsPhotosTheme
@Composable
fun HomeScreen(
    marsUiState: ScreenState,
    paddingValues: PaddingValues,
    onLoadMore: () -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Adaptive(160.dp),
        modifier = Modifier.padding(horizontal = 4.dp),
        contentPadding = paddingValues,
        verticalArrangement = Arrangement.Center,
        horizontalArrangement = Arrangement.Center
    ) {


        itemsIndexed(marsUiState.photos, key = { index, photo -> photo.id }) { index, photo ->
            MarsPhotoCard(photo)


            if (index == marsUiState.photos.lastIndex - 5 && !marsUiState.isLoading) {
                onLoadMore()
            }
        }




        if (marsUiState.isLoading) {
            item {
                Image(
                    modifier = Modifier.size(200.dp),
                    painter = painterResource(R.drawable.loading_img),
                    contentDescription = stringResource(R.string.loading)
                )
            }
        }

        if (marsUiState.error != null) {
            item {
                Column(
                    modifier = Modifier,
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_connection_error),
                        contentDescription = ""
                    )
                    Text(text = marsUiState.error, modifier = Modifier.padding(16.dp))
                }
            }

        }


    }

}