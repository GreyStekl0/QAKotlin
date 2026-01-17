package demo

import kotlinx.coroutines.delay

/**
 * Репозиторий пользователей с suspend-функциями.
 */
class UserRepository {
    suspend fun fetchUser(id: Long): User {
        delay(1000) // Имитация сетевого запроса
        return User(id, "User$id", "user$id@example.com")
    }

    suspend fun fetchAllUsers(): List<User> {
        delay(2000) // Имитация долгого запроса
        return listOf(
            User(1, "Alice", "alice@example.com"),
            User(2, "Bob", "bob@example.com"),
            User(3, "Charlie", "charlie@example.com"),
        )
    }

    suspend fun saveUser(user: User): Boolean {
        delay(500) // Имитация записи в БД
        return true
    }
}

data class User(
    val id: Long,
    val name: String,
    val email: String,
)
