package com.zeyadmamoun.sonrel.domain.repo

import com.zeyadmamoun.sonrel.domain.model.Podcast
import com.zeyadmamoun.sonrel.domain.model.PodcastDetails
import com.zeyadmamoun.sonrel.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PodcastsRepository {
    fun searchPodcasts(query: String): Flow<Resource<List<Podcast>>>
    fun lookupPodcast(ids: List<Long>): Flow<Resource<PodcastDetails>>
    fun getTopPodcasts(
        country: String = DEFAULT_COUNTRY,
        limit: Int = DEFAULT_TOP_CHARTS_LIMIT,
        genreId: Int? = null,
    ): Flow<Resource<List<Podcast>>>

    companion object {
        const val DEFAULT_COUNTRY = "eg"
        const val DEFAULT_TOP_CHARTS_LIMIT = 10
    }
}