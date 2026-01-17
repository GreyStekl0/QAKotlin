package demo

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

/**
 * Сервис с инжектируемым диспетчером — паттерн для тестирования.
 */
class UserService(
    private val repository: UserRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
) {
    suspend fun getUser(id: Long): User =
        withContext(dispatcher) {
            repository.fetchUser(id)
        }

    suspend fun getAllUsers(): List<User> =
        withContext(dispatcher) {
            repository.fetchAllUsers()
        }

    /**
     * Flow пользователей — загружает по одному с задержкой.
     */
    fun getUsersFlow(ids: List<Long>): Flow<User> =
        flow {
            for (id in ids) {
                val user = repository.fetchUser(id)
                emit(user)
            }
        }.flowOn(dispatcher)
}
