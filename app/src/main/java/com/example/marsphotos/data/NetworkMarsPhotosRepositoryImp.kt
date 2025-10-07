package com.example.marsphotos.data

import com.example.marsphotos.model.MarsPhoto

import com.example.marsphotos.network.MarsApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class NetworkMarsPhotosRepositoryImp @Inject constructor(
    private val marsApi: MarsApiService
) : MarsPhotosRepository {

    override suspend fun getMarsPhotos(page: Int, limit: Int): List<MarsPhoto> {
        return marsApi.getPhotos(page, limit)
    }
}
