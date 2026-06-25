package com.perks.repository

import com.perks.domain.Card
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface CardRepository : JpaRepository<Card, UUID> {
    fun findAllByUserId(userId: UUID): List<Card>
    fun findByIdAndUserId(id: UUID, userId: UUID): Card?
}
