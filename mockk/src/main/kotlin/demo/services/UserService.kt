package demo.services

import demo.models.User

/**
 * Сервис для работы с пользователями.
 * Использует UserRepository — который мы будем мокать в тестах.
 */
class UserService(
    private val repository: UserRepository,
) {
    fun getUserById(id: Long): User? = repository.findById(id)

    fun getAllUsers(): List<User> = repository.findAll()

    fun createUser(
        name: String,
        email: String,
    ): User {
        val user = User(id = System.currentTimeMillis(), name = name, email = email)
        return repository.save(user)
    }

    fun deleteUser(id: Long): Boolean {
        val user = repository.findById(id)
        return if (user != null) {
            repository.delete(id)
        } else {
            false
        }
    }

    fun getUserNameUpperCase(id: Long): String? = repository.findById(id)?.name?.uppercase()
}
