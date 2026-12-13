package com.zeyadmamoun.aloud.data.network

import com.zeyadmamoun.aloud.data.network.dto.ITunesLookupResponseDto
import com.zeyadmamoun.aloud.data.network.dto.ITunesSearchResponseDto
import com.zeyadmamoun.aloud.data.network.dto.ITunesTopChartsResponseDto

interface RemoteDataSource {

    suspend fun searchPodcasts(query: String): ITunesSearchResponseDto
    suspend fun lookupPodcasts(ids: List<Long>): ITunesLookupResponseDto
    suspend fun getTopPodcasts(
        country: String = DEFAULT_COUNTRY,
        limit: Int = DEFAULT_TOP_CHARTS_LIMIT,
        genreId: Int? = null,
    ): ITunesTopChartsResponseDto

    companion object {
        const val DEFAULT_COUNTRY = "eg"
        const val DEFAULT_TOP_CHARTS_LIMIT = 10
    }
}