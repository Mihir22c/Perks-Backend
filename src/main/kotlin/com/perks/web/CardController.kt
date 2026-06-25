package com.perks.web

import com.perks.dto.CardDto
import com.perks.dto.CreateCardRequest
import com.perks.service.CardService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/cards")
@Tag(name = "Cards")
@SecurityRequirement(name = "bearerAuth")
class CardController(private val cardService: CardService) {

    @Operation(summary = "List the authenticated user's loyalty cards")
    @GetMapping
    fun list(@AuthenticationPrincipal userId: UUID): List<CardDto> =
        cardService.list(userId)

    @Operation(summary = "Add a loyalty card (metadata only; the number stays on-device)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @AuthenticationPrincipal userId: UUID,
        @Valid @RequestBody req: CreateCardRequest,
    ): CardDto = cardService.create(userId, req)

    @Operation(summary = "Delete one of the authenticated user's cards")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(
        @AuthenticationPrincipal userId: UUID,
        @PathVariable id: UUID,
    ) = cardService.delete(userId, id)
}
