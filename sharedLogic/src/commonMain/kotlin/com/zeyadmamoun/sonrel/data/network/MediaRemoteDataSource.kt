package com.zeyadmamoun.sonrel.data.network

import com.zeyadmamoun.sonrel.data.network.dto.ITunesLookupResponseDto
import com.zeyadmamoun.sonrel.data.network.dto.ITunesSearchResponseDto
import com.zeyadmamoun.sonrel.data.network.dto.ITunesTopChartsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class MediaRemoteDataSource(
    private val client: HttpClient
): RemoteDataSource {
    override suspend fun searchPodcasts(query: String): ITunesSearchResponseDto {
        return client.get("https://itunes.apple.com/search"){
            url{
                parameters.append("term",query)
                parameters.append("media","podcast")
            }
        }.body()
    }

    override suspend fun lookupPodcasts(ids: List<Long>): ITunesLookupResponseDto {
        return client.get("https://itunes.apple.com/lookup"){
            url{
                parameters.append("id", ids.joinToString(","))
                parameters.append("entity","podcastEpisode")
            }
        }.body()
    }

    override suspend fun getTopPodcasts(
        country: String,
        limit: Int,
        genreId: Int?,
    ): ITunesTopChartsResponseDto {
        val normalizedCountry = country.trim().lowercase().ifEmpty { RemoteDataSource.DEFAULT_COUNTRY }
        val genreSegment = genreId?.let { "genre=$it/" }.orEmpty()
        return client.get(
            "https://itunes.apple.com/$normalizedCountry/rss/toppodcasts/limit=$limit/${genreSegment}json"
        ).body()
    }
}