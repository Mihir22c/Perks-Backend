package com.perks

import com.fasterxml.jackson.databind.ObjectMapper
import org.hamcrest.Matchers.greaterThan
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PerksApiIntegrationTest {

    @Autowired private lateinit var mockMvc: MockMvc
    @Autowired private lateinit var mapper: ObjectMapper

    @Test
    fun `offers endpoint is public and returns seeded data`() {
        mockMvc.get("/api/offers")
            .andExpect { status { isOk() } }
            .andExpect { jsonPath("$.length()") { value(greaterThan(0)) } }
    }

    @Test
    fun `cards require auth`() {
        mockMvc.get("/api/cards").andExpect { status { isForbidden() } }
    }

    @Test
    fun `register then create and list a card`() {
        val reg = mockMvc.post("/api/auth/register") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"email":"flow@test.com","password":"password123"}"""
        }.andExpect { status { isOk() } }.andReturn()

        val token = mapper.readTree(reg.response.contentAsString).get("token").asText()
        val bearer = "Bearer $token"

        mockMvc.post("/api/cards") {
            header("Authorization", bearer)
            contentType = MediaType.APPLICATION_JSON
            content = """{"storeName":"FreshMart","colorHex":"#22AA55"}"""
        }.andExpect { status { isCreated() } }
            .andExpect { jsonPath("$.storeName") { value("FreshMart") } }

        mockMvc.get("/api/cards") {
            header("Authorization", bearer)
        }.andExpect { status { isOk() } }
            .andExpect { jsonPath("$.length()") { value(1) } }
    }
}
