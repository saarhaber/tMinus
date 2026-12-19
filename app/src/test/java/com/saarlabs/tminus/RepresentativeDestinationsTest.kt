package com.saarlabs.tminus

import com.saarlabs.tminus.network.representativeDestinations
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import org.junit.Assert.assertEquals
import org.junit.Test

public class RepresentativeDestinationsTest {
    @Test
    public fun canonicalRailAndBusTripsBothContributeWithoutSchedules() {
        val stops = listOf(
            Fixtures.stop("Davis"),
            Fixtures.stop("70063", parent = "Davis"),
            Fixtures.stop("70064", parent = "Davis"),
            Fixtures.stop("70075", parent = "Park"),
            Fixtures.stop("Park"),
            Fixtures.stop("Alewife"),
            Fixtures.stop("Bus"),
            Fixtures.stop("Unrelated"),
        ).associateBy { it.id }
        val doc = Json.parseToJsonElement(
            """
            {"included":[
              {"type":"trip","id":"canonical-Red-C1-0","relationships":{"stops":{"data":[
                {"id":"Alewife"},{"id":"70063"},{"id":"70075"}]}}},
              {"type":"trip","id":"bus","relationships":{"stops":{"data":[
                {"id":"Davis"},{"id":"Bus"},{"id":"70064"}]}}},
              {"type":"trip","relationships":{"stops":{"data":[{"id":"Park"},{"id":"Unrelated"}]}}},
              {"type":"trip","relationships":{"stops":{"data":null}}}
            ]}
            """.trimIndent(),
        ).jsonObject

        assertEquals(setOf("Alewife", "Park", "Bus"), representativeDestinations(doc, "Davis", stops))
    }
}
