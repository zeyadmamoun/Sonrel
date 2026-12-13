package com.zeyadmamoun.sonrel.data.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonTransformingSerializer

/**
 * Response envelope for
 * `GET https://itunes.apple.com/{country}/rss/toppodcasts/limit={limit}/[genre={genreId}/]json`.
 */
@Serializable
data class ITunesTopChartsResponseDto(
    val feed: TopChartsFeedDto? = null,
)

@Serializable
data class TopChartsFeedDto(
    val author: TopChartFeedAuthorDto? = null,
    @Serializable(with = TopChartEntryListSerializer::class)
    val entry: List<TopChartEntryDto> = emptyList(),
    val updated: TopChartLabelDto? = null,
    val rights: TopChartLabelDto? = null,
    val title: TopChartLabelDto? = null,
    val icon: TopChartLabelDto? = null,
    val id: TopChartLabelDto? = null,
)

@Serializable
data class TopChartFeedAuthorDto(
    val name: TopChartLabelDto? = null,
    val uri: TopChartLabelDto? = null,
)

@Serializable
data class TopChartEntryDto(
    @SerialName("im:name")
    val name: TopChartLabelDto? = null,
    @SerialName("im:image")
    @Serializable(with = TopChartImageListSerializer::class)
    val images: List<TopChartImageDto> = emptyList(),
    val summary: TopChartLabelDto? = null,
    @SerialName("im:price")
    val price: TopChartPriceDto? = null,
    @SerialName("im:contentType")
    val contentType: TopChartContentTypeDto? = null,
    val rights: TopChartLabelDto? = null,
    val title: TopChartLabelDto? = null,
    @Serializable(with = TopChartLinkListSerializer::class)
    val link: List<TopChartLinkDto> = emptyList(),
    val id: TopChartIdDto? = null,
    @SerialName("im:artist")
    val artist: TopChartArtistDto? = null,
    val category: TopChartCategoryDto? = null,
    @SerialName("im:releaseDate")
    val releaseDate: TopChartReleaseDateDto? = null,
)

@Serializable
data class TopChartLabelDto(
    val label: String? = null,
)

@Serializable
data class TopChartImageDto(
    val label: String? = null,
    val attributes: TopChartImageAttributesDto? = null,
)

@Serializable
data class TopChartImageAttributesDto(
    val height: String? = null,
)

@Serializable
data class TopChartPriceDto(
    val label: String? = null,
    val attributes: TopChartPriceAttributesDto? = null,
)

@Serializable
data class TopChartPriceAttributesDto(
    val amount: String? = null,
    val currency: String? = null,
)

@Serializable
data class TopChartContentTypeDto(
    val attributes: TopChartContentTypeAttributesDto? = null,
)

@Serializable
data class TopChartContentTypeAttributesDto(
    val term: String? = null,
    val label: String? = null,
)

@Serializable
data class TopChartLinkDto(
    val attributes: TopChartLinkAttributesDto? = null,
)

@Serializable
data class TopChartLinkAttributesDto(
    val rel: String? = null,
    val type: String? = null,
    val href: String? = null,
)

@Serializable
data class TopChartIdDto(
    val label: String? = null,
    val attributes: TopChartIdAttributesDto? = null,
)

@Serializable
data class TopChartIdAttributesDto(
    @SerialName("im:id")
    val imId: String? = null,
)

@Serializable
data class TopChartArtistDto(
    val label: String? = null,
    val attributes: TopChartArtistAttributesDto? = null,
)

@Serializable
data class TopChartArtistAttributesDto(
    val href: String? = null,
)

@Serializable
data class TopChartCategoryDto(
    val attributes: TopChartCategoryAttributesDto? = null,
)

@Serializable
data class TopChartCategoryAttributesDto(
    @SerialName("im:id")
    val imId: String? = null,
    val term: String? = null,
    val scheme: String? = null,
    val label: String? = null,
)

@Serializable
data class TopChartReleaseDateDto(
    val label: String? = null,
    val attributes: TopChartLabelDto? = null,
)

/**
 * Apple's RSS JSON converter emits a single JSON object instead of an array when
 * a feed contains only one entry (e.g. `limit=1`). This normalizes both shapes to a list.
 */
object TopChartEntryListSerializer :
    JsonTransformingSerializer<List<TopChartEntryDto>>(ListSerializer(TopChartEntryDto.serializer())) {
    override fun transformDeserialize(element: JsonElement): JsonElement = when (element) {
        is JsonArray -> element
        is JsonNull -> JsonArray(emptyList())
        else -> JsonArray(listOf(element))
    }
}

/**
 * Handles Apple RSS `im:image` nodes whether emitted as a single object or an array.
 */
object TopChartImageListSerializer :
    JsonTransformingSerializer<List<TopChartImageDto>>(ListSerializer(TopChartImageDto.serializer())) {
    override fun transformDeserialize(element: JsonElement): JsonElement = when (element) {
        is JsonArray -> element
        is JsonNull -> JsonArray(emptyList())
        else -> JsonArray(listOf(element))
    }
}

/**
 * Handles Apple RSS `link` nodes whether emitted as a single object or an array.
 */
object TopChartLinkListSerializer :
    JsonTransformingSerializer<List<TopChartLinkDto>>(ListSerializer(TopChartLinkDto.serializer())) {
    override fun transformDeserialize(element: JsonElement): JsonElement = when (element) {
        is JsonArray -> element
        is JsonNull -> JsonArray(emptyList())
        else -> JsonArray(listOf(element))
    }
}
