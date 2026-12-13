package com.zeyadmamoun.sonrel.data.network.dto

import kotlinx.serialization.Serializable

/**
 * Raw Apple iTunes podcast episode item returned by `/lookup?id=...&entity=podcastEpisode`.
 */
@Serializable
data class PodcastEpisodeDto(
    val wrapperType: String? = null,
    val kind: String? = null,
    val trackId: Long? = null,
    val collectionId: Long? = null,
    val collectionName: String? = null,
    val trackName: String? = null,
    val episodeGuid: String? = null,
    val description: String? = null,
    val shortDescription: String? = null,
    val releaseDate: String? = null,
    val trackTimeMillis: Long? = null,
    val episodeUrl: String? = null,
    val previewUrl: String? = null,
    val episodeFileExtension: String? = null,
    val episodeContentType: String? = null,
    val feedUrl: String? = null,
    val trackViewUrl: String? = null,
    val collectionViewUrl: String? = null,
    val artworkUrl60: String? = null,
    val artworkUrl160: String? = null,
    val artworkUrl600: String? = null,
    val contentAdvisoryRating: String? = null,
    val closedCaptioning: String? = null,
    val country: String? = null,
    val genres: List<EpisodeGenreDto> = emptyList(),
) : ITunesLookupItemDto

@Serializable
data class EpisodeGenreDto(
    val id: String? = null,
    val name: String = "",
)
