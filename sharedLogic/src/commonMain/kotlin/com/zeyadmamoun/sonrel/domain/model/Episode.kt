package com.zeyadmamoun.sonrel.domain.model

/**
 * Clean, API-agnostic representation of a playable podcast episode
 * (usable for both iTunes `/lookup?entity=podcastEpisode` and RSS feed episodes).
 */
data class Episode(
    val id: Long,
    val podcastId: Long,
    val podcastTitle: String,
    val guid: String?,
    val title: String,
    val description: String?,
    val shortDescription: String?,
    val audioUrl: String?,
    val audioFileExtension: String?,
    val durationMillis: Long?,
    val releaseDate: String?,
    val artworkUrl: String?,
    val thumbnailUrl: String?,
    val isExplicit: Boolean,
    val genres: List<String>,
    val episodeWebUrl: String?,
)
