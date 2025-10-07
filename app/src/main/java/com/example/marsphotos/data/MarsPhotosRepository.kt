package com.example.marsphotos.data

import com.example.marsphotos.model.MarsPhoto
import kotlinx.coroutines.flow.Flow

interface MarsPhotosRepository {
     suspend fun getMarsPhotos(page: Int, limit: Int): List<MarsPhoto>
}
