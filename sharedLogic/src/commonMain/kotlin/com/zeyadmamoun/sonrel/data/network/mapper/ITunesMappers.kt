package com.zeyadmamoun.sonrel.data.network.mapper

import com.zeyadmamoun.sonrel.domain.model.Episode
import com.zeyadmamoun.sonrel.domain.model.Podcast
import com.zeyadmamoun.sonrel.domain.model.PodcastDetails
import com.zeyadmamoun.sonrel.data.network.dto.ITunesLookupResponseDto
import com.zeyadmamoun.sonrel.data.network.dto.ITunesSearchResponseDto
import com.zeyadmamoun.sonrel.data.network.dto.ITunesTopChartsResponseDto
import com.zeyadmamoun.sonrel.data.network.dto.PodcastDto
import com.zeyadmamoun.sonrel.data.network.dto.PodcastEpisodeDto
import com.zeyadmamoun.sonrel.data.network.dto.TopChartEntryDto

fun PodcastDto.toDomain(): Podcast? {
    val id = collectionId ?: trackId ?: return null
    val title = collectionName?.takeIf { it.isNotBlank() }
        ?: trackName?.takeIf { it.isNotBlank() }
        ?: return null

    return Podcast(
        id = id,
        title = title,
        author = artistName.orEmpty(),
        artworkUrl = artworkUrl600 ?: artworkUrl100 ?: artworkUrl60 ?: artworkUrl30,
        thumbnailUrl = artworkUrl100 ?: artworkUrl60 ?: artworkUrl600 ?: artworkUrl30,
        feedUrl = feedUrl?.takeIf { it.isNotBlank() },
        primaryGenre = primaryGenreName?.takeIf { it.isNotBlank() },
        genres = genres.filter { it.isNotBlank() },
        episodeCount = trackCount,
        isExplicit = collectionExplicitness.equals("explicit", ignoreCase = true) ||
            trackExplicitness.equals("explicit", ignoreCase = true) ||
            contentAdvisoryRating.equals("Explicit", ignoreCase = true),
        latestReleaseDate = releaseDate?.takeIf { it.isNotBlank() },
        storeUrl = collectionViewUrl?.takeIf { it.isNotBlank() },
        country = country?.takeIf { it.isNotBlank() },
    )
}

fun PodcastEpisodeDto.toDomain(): Episode? {
    val id = trackId ?: return null
    val podcastId = collectionId ?: return null
    val title = trackName?.takeIf { it.isNotBlank() } ?: return null

    return Episode(
        id = id,
        podcastId = podcastId,
        podcastTitle = collectionName.orEmpty(),
        guid = episodeGuid?.takeIf { it.isNotBlank() },
        title = title,
        description = description?.takeIf { it.isNotBlank() },
        shortDescription = shortDescription?.takeIf { it.isNotBlank() },
        audioUrl = episodeUrl?.takeIf { it.isNotBlank() } ?: previewUrl?.takeIf { it.isNotBlank() },
        audioFileExtension = episodeFileExtension?.takeIf { it.isNotBlank() },
        durationMillis = trackTimeMillis,
        releaseDate = releaseDate?.takeIf { it.isNotBlank() },
        artworkUrl = artworkUrl600 ?: artworkUrl160 ?: artworkUrl60,
        thumbnailUrl = artworkUrl160 ?: artworkUrl60 ?: artworkUrl600,
        isExplicit = contentAdvisoryRating.equals("Explicit", ignoreCase = true),
        genres = genres.mapNotNull { it.name.takeIf(String::isNotBlank) },
        episodeWebUrl = trackViewUrl?.takeIf { it.isNotBlank() },
    )
}

fun ITunesSearchResponseDto.toDomain(): List<Podcast> =
    results.mapNotNull { it.toDomain() }

/**
 * Extracts all podcast shows from a `/lookup` response—useful for single-ID metadata
 * lookups (`/lookup?id=123`) and batched refreshes (`/lookup?id=123,456`).
 */
fun ITunesLookupResponseDto.toPodcasts(): List<Podcast> =
    results.filterIsInstance<PodcastDto>().mapNotNull { it.toDomain() }

/**
 * Splits a `/lookup?id=...&entity=podcastEpisode` response into the show metadata
 * and its list of episodes.
 */
fun ITunesLookupResponseDto.toPodcastDetails(): PodcastDetails? {
    val podcast = results.filterIsInstance<PodcastDto>().firstOrNull()?.toDomain() ?: return null
    val episodes = results.filterIsInstance<PodcastEpisodeDto>().mapNotNull { it.toDomain() }
    return PodcastDetails(
        podcast = podcast,
        episodes = episodes,
    )
}

fun TopChartEntryDto.toDomain(country: String? = null): Podcast? {
    val podcastId = id?.attributes?.imId?.toLongOrNull() ?: return null
    val podcastTitle = name?.label?.takeIf { it.isNotBlank() }
        ?: title?.label?.takeIf { it.isNotBlank() }
        ?: return null

    val validImages = images.filter { !it.label.isNullOrBlank() }
    val artworkUrl = validImages
        .maxByOrNull { it.attributes?.height?.toIntOrNull() ?: 0 }
        ?.label
    val thumbnailUrl = validImages
        .firstOrNull { it.attributes?.height == "100" }?.label
        ?: validImages.firstOrNull { it.attributes?.height == "60" }?.label
        ?: artworkUrl

    val primaryGenre = category?.attributes?.label?.takeIf { it.isNotBlank() }
        ?: category?.attributes?.term?.takeIf { it.isNotBlank() }

    val storeUrl = link
        .firstOrNull { it.attributes?.rel.equals("alternate", ignoreCase = true) }
        ?.attributes?.href?.takeIf { it.isNotBlank() }
        ?: link.firstOrNull()?.attributes?.href?.takeIf { it.isNotBlank() }
        ?: id.label?.takeIf { it.isNotBlank() }

    return Podcast(
        id = podcastId,
        title = podcastTitle,
        author = artist?.label.orEmpty(),
        artworkUrl = artworkUrl,
        thumbnailUrl = thumbnailUrl,
        feedUrl = null,
        primaryGenre = primaryGenre,
        genres = listOfNotNull(primaryGenre),
        episodeCount = null,
        isExplicit = false,
        latestReleaseDate = releaseDate?.label?.takeIf { it.isNotBlank() },
        storeUrl = storeUrl,
        country = country?.trim()?.uppercase()?.takeIf { it.isNotBlank() },
        description = summary?.label?.takeIf { it.isNotBlank() },
    )
}

/**
 * Extracts all ranked podcasts from an Apple RSS Top Charts response.
 */
fun ITunesTopChartsResponseDto.toDomain(country: String? = null): List<Podcast> =
    feed?.entry.orEmpty().mapNotNull { it.toDomain(country = country) }
