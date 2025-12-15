package com.ethora.data.util.serializer

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

object ZonedDateTimeSerializer : KSerializer<ZonedDateTime> {

    private val formatter = DateTimeFormatter.ISO_ZONED_DATE_TIME

    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor(
        serialName = "ZonedDateTime",
        kind = PrimitiveKind.STRING
    )

    override fun serialize(encoder: Encoder, value: ZonedDateTime) {
        val utcValue = value.withZoneSameInstant(ZoneOffset.UTC)
        encoder.encodeString(formatter.format(utcValue))
    }

    override fun deserialize(decoder: Decoder): ZonedDateTime {
        val parsed = ZonedDateTime.parse(decoder.decodeString(), formatter)
        return if (parsed.zone == ZoneOffset.UTC) parsed else parsed.withZoneSameInstant(ZoneOffset.UTC)
    }

}