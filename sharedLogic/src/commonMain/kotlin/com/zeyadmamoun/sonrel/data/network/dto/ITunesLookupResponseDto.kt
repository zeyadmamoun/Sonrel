package com.zeyadmamoun.sonrel.data.network.dto

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/**
 * Response envelope for `GET https://itunes.apple.com/lookup`.
 *
 * When called with `entity=podcastEpisode`, [results] mixes the podcast show object
 * ([PodcastDto]) at index 0 with individual episodes ([PodcastEpisodeDto]) afterwards.
 * When called with one or more comma-separated IDs without `entity=podcastEpisode`,
 * [results] contains only [PodcastDto] items.
 */
@Serializable
data class ITunesLookupResponseDto(
    val resultCount: Int = 0,
    val results: List<ITunesLookupItemDto> = emptyList(),
)

/**
 * Polymorphic item inside [ITunesLookupResponseDto.results].
 *
 * Needed because Apple's `/lookup` endpoint returns different JSON schemas in the same
 * `results[]` array—most notably `genres` is `List<String>` on a podcast show, but
 * `List<EpisodeGenreDto>` (`{id, name}`) on a podcast episode.
 */
@Serializable(with = ITunesLookupItemSerializer::class)
sealed interface ITunesLookupItemDto

/**
 * Safe fallback for any unexpected `wrapperType` / `kind` returned by Apple's API.
 */
@Serializable(with = UnknownLookupItemSerializer::class)
data object UnknownLookupItemDto : ITunesLookupItemDto

object ITunesLookupItemSerializer :
    JsonContentPolymorphicSerializer<ITunesLookupItemDto>(ITunesLookupItemDto::class) {

    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<ITunesLookupItemDto> {
        val obj = element.jsonObject
        val kind = obj["kind"]?.jsonPrimitive?.contentOrNull
        val wrapperType = obj["wrapperType"]?.jsonPrimitive?.contentOrNull

        return when {
            kind == "podcast-episode" || wrapperType == "podcastEpisode" ->
                PodcastEpisodeDto.serializer()

            kind == "podcast" || wrapperType == "track" || wrapperType == "collection" ->
                PodcastDto.serializer()

            else -> UnknownLookupItemDto.serializer()
        }
    }
}

object UnknownLookupItemSerializer : KSerializer<UnknownLookupItemDto> {
    override val descriptor: SerialDescriptor = JsonElement.serializer().descriptor

    override fun deserialize(decoder: Decoder): UnknownLookupItemDto {
        decoder.decodeSerializableValue(JsonElement.serializer())
        return UnknownLookupItemDto
    }

    override fun serialize(encoder: Encoder, value: UnknownLookupItemDto) {
        encoder.encodeSerializableValue(JsonElement.serializer(), JsonObject(emptyMap()))
    }
}
