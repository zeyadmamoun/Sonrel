package com.zeyadmamoun.aloud.data.repo

import co.touchlab.kermit.Logger
import com.zeyadmamoun.aloud.data.network.RemoteDataSource
import com.zeyadmamoun.aloud.data.network.mapper.toDomain
import com.zeyadmamoun.aloud.data.network.mapper.toPodcastDetails
import com.zeyadmamoun.aloud.domain.model.Podcast
import com.zeyadmamoun.aloud.domain.model.PodcastDetails
import com.zeyadmamoun.aloud.domain.repo.PodcastsRepository
import com.zeyadmamoun.aloud.domain.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class PodcastsRepositoryImpl(
    private val remoteDataSource: RemoteDataSource
) : PodcastsRepository {

    override fun searchPodcasts(query: String): Flow<Resource<List<Podcast>>> = flow {

        emit(Resource.Loading)

        val data = remoteDataSource.searchPodcasts(query)
        emit(Resource.Success(data.toDomain()))

    }.catch { e ->
        Logger.e(e.cause.toString())
        emit(Resource.Failure(e.message.toString()))
    }.flowOn(Dispatchers.IO)

    override fun lookupPodcast(ids: List<Long>): Flow<Resource<PodcastDetails>> = flow {

        emit(Resource.Loading)

        val data = remoteDataSource.lookupPodcasts(ids).toPodcastDetails()
        if (data != null) {
            emit(Resource.Success(data))
        } else {
            Logger.i("null podcasts")
            emit(Resource.Failure("null podcasts"))
        }

    }.catch { e ->
        Logger.e(e.cause.toString())
        emit(Resource.Failure(e.message.toString()))
    }.flowOn(Dispatchers.IO)

    override fun getTopPodcasts(
        country: String,
        limit: Int,
        genreId: Int?,
    ): Flow<Resource<List<Podcast>>> = flow {

        emit(Resource.Loading)

        val data = remoteDataSource.getTopPodcasts(
            country = country,
            limit = limit,
            genreId = genreId,
        )
        emit(Resource.Success(data.toDomain(country = country)))

    }.catch { e ->
        Logger.e(e.cause.toString())
        emit(Resource.Failure(e.message.toString()))
    }.flowOn(Dispatchers.IO)
}