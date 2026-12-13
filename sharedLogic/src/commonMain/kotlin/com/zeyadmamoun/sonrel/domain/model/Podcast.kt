package com.zeyadmamoun.sonrel.domain.model

/**
 * Clean, API-agnostic representation of a podcast show used across repositories,
 * ViewModels, and UI (whether sourced from `/search`, `/lookup`, or Top Charts).
 */
data class Podcast(
    val id: Long,
    val title: String,
    val author: String,
    val artworkUrl: String?,
    val thumbnailUrl: String?,
    val feedUrl: String?,
    val primaryGenre: String?,
    val genres: List<String>,
    val episodeCount: Int?,
    val isExplicit: Boolean,
    val latestReleaseDate: String?,
    val storeUrl: String?,
    val country: String?,
    val description: String? = null,
)
