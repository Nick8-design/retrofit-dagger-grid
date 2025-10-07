
package com.example.marsphotos.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marsphotos.data.MarsPhotosRepository
import com.example.marsphotos.data.NetworkMarsPhotosRepositoryImp
import com.example.marsphotos.model.MarsPhoto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class MarsViewModel @Inject constructor(
    private val marsPhotosRepository: MarsPhotosRepository
) : ViewModel() {

    private var currentPage = 1
    private val limit = 20

    val state = MutableStateFlow(ScreenState(isLoading = true))

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        viewModelScope.launch {
            try {
                state.value = state.value.copy(isLoading = true)
                val newPhotos = marsPhotosRepository.getMarsPhotos(currentPage, limit)
                val updatedList = state.value.photos + newPhotos
                state.value = ScreenState(isLoading = false, photos = updatedList)
                currentPage++
            } catch (e: IOException) {
                state.value = ScreenState(isLoading = false, error = "Network error")
            } catch (e: HttpException) {
                state.value = ScreenState(isLoading = false, error = "Server error ${e.code()}")
            }
        }
    }
}





