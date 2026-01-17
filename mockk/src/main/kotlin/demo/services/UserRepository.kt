package demo.services

import demo.models.User

/**
 * Интерфейс репозитория пользователей.
 * Будем мокать его в тестах.
 */
interface UserRepository {
    fun findById(id: Long): User?

    fun findAll(): List<User>

    fun save(user: User): User

    fun delete(id: Long): Boolean
}
