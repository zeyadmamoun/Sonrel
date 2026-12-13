package com.zeyadmamoun.sonrel.data.network.dto

import kotlinx.serialization.Serializable

/**
 * Response envelope for `GET https://itunes.apple.com/search?media=podcast&entity=podcast...`.
 */
@Serializable
data class ITunesSearchResponseDto(
    val resultCount: Int = 0,
    val results: List<PodcastDto> = emptyList(),
)
