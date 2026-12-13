package com.zeyadmamoun.sonrel.domain.model

/**
 * Domain aggregate returned for a podcast detail lookup (`/lookup?id=...&entity=podcastEpisode`).
 */
data class PodcastDetails(
    val podcast: Podcast,
    val episodes: List<Episode>,
)
