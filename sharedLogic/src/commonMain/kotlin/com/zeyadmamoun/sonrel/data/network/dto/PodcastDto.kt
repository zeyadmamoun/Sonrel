package com.zeyadmamoun.sonrel.data.network.dto

import kotlinx.serialization.Serializable

/**
 * Raw Apple iTunes podcast show item returned by both `/search` and `/lookup`.
 */
@Serializable
data class PodcastDto(
    val wrapperType: String? = null,
    val kind: String? = null,
    val collectionId: Long? = null,
    val trackId: Long? = null,
    val artistId: Long? = null,
    val artistName: String? = null,
    val collectionName: String? = null,
    val trackName: String? = null,
    val collectionViewUrl: String? = null,
    val feedUrl: String? = null,
    val artworkUrl30: String? = null,
    val artworkUrl60: String? = null,
    val artworkUrl100: String? = null,
    val artworkUrl600: String? = null,
    val releaseDate: String? = null,
    val collectionExplicitness: String? = null,
    val trackExplicitness: String? = null,
    val contentAdvisoryRating: String? = null,
    val trackCount: Int? = null,
    val country: String? = null,
    val primaryGenreName: String? = null,
    val genreIds: List<String> = emptyList(),
    val genres: List<String> = emptyList(),
) : ITunesLookupItemDto
