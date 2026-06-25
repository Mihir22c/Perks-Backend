package com.perks.service

import com.perks.domain.Card
import com.perks.dto.CardDto
import com.perks.dto.CreateCardRequest
import com.perks.repository.CardRepository
import com.perks.repository.UserRepository
import com.perks.web.CardNotFoundException
import com.perks.web.InvalidCredentialsException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class CardService(
    private val cardRepository: CardRepository,
    private val userRepository: UserRepository,
) {
    @Transactional(readOnly = true)
    fun list(userId: UUID): List<CardDto> =
        cardRepository.findAllByUserId(userId).map { it.toDto() }

    @Transactional
    fun create(userId: UUID, req: CreateCardRequest): CardDto {
        val user = userRepository.findById(userId)
            .orElseThrow { InvalidCredentialsException() }
        val card = cardRepository.save(
            Card(storeName = req.storeName.trim(), colorHex = req.colorHex, user = user),
        )
        return card.toDto()
    }

    @Transactional
    fun delete(userId: UUID, cardId: UUID) {
        val card = cardRepository.findByIdAndUserId(cardId, userId)
            ?: throw CardNotFoundException(cardId)
        cardRepository.delete(card)
    }
}

internal fun Card.toDto() = CardDto(
    id = requireNotNull(id),
    storeName = storeName,
    colorHex = colorHex,
)
