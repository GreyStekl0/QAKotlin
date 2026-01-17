package demo

import demo.models.User
import demo.services.UserRepository
import demo.services.UserService
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import io.mockk.verifyOrder
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

/**
 * Демонстрация базовых возможностей MockK:
 * - mockk() — создание мока
 * - every { } returns — задание поведения
 * - verify { } — проверка вызовов
 */
class MockkBasicsTest {
    // Создаём мок репозитория
    private val repository: UserRepository = mockk()
    private lateinit var userService: UserService

    @Before
    fun setUp() {
        userService = UserService(repository)
    }

    @After
    fun tearDown() {
        // Очищаем все моки после каждого теста
        clearAllMocks()
    }

    // ============================================================
    // 1. БАЗОВОЕ СОЗДАНИЕ МОКА И every/returns
    // ============================================================

    @Test
    fun `every-returns - задаём возвращаемое значение`() {
        // GIVEN: настраиваем мок — при вызове findById(1) вернуть пользователя
        val expectedUser = User(1, "Alice", "alice@example.com")
        every { repository.findById(1) } returns expectedUser

        // WHEN: вызываем сервис
        val result = userService.getUserById(1)

        // THEN: получаем ожидаемый результат
        assertEquals(expectedUser, result)
    }

    @Test
    fun `every-returns null - мок может возвращать null`() {
        // GIVEN: настраиваем мок — findById вернёт null
        every { repository.findById(any()) } returns null

        // WHEN
        val result = userService.getUserById(999)

        // THEN
        assertNull(result)
    }

    // ============================================================
    // 2. VERIFY — проверка что методы были вызваны
    // ============================================================

    @Test
    fun `verify - проверяем что метод был вызван`() {
        // GIVEN
        every { repository.findById(1) } returns User(1, "Bob", "bob@test.com")

        // WHEN
        userService.getUserById(1)

        // THEN: проверяем, что findById был вызван ровно 1 раз с аргументом 1
        verify(exactly = 1) { repository.findById(1) }
    }

    @Test
    fun `verify - проверяем количество вызовов`() {
        // GIVEN
        every { repository.findById(any()) } returns User(1, "Test", "test@test.com")

        // WHEN: вызываем несколько раз
        userService.getUserById(1)
        userService.getUserById(2)
        userService.getUserById(3)

        // THEN: проверяем общее количество вызовов
        verify(exactly = 3) { repository.findById(any()) }
    }

    @Test
    fun `verifyOrder - проверяем порядок вызовов`() {
        // GIVEN
        val user = User(1, "Alice", "alice@test.com")
        every { repository.findById(1) } returns user
        every { repository.delete(1) } returns true

        // WHEN
        userService.deleteUser(1)

        // THEN: проверяем, что сначала был findById, потом delete
        verifyOrder {
            repository.findById(1)
            repository.delete(1)
        }
    }

    // ============================================================
    // 3. ARGUMENT MATCHERS — сопоставление аргументов
    // ============================================================

    @Test
    fun `any() - соответствует любому аргументу`() {
        // GIVEN: any() соответствует любому значению типа Long
        every { repository.findById(any()) } returns User(0, "Generic", "generic@test.com")

        // WHEN
        val user1 = userService.getUserById(1)
        val user2 = userService.getUserById(999)

        // THEN: оба вызова вернули одинаковый результат
        assertEquals("Generic", user1?.name)
        assertEquals("Generic", user2?.name)
    }

    @Test
    fun `match() - кастомный матчер`() {
        // GIVEN: задаём поведение только для id > 100
        every { repository.findById(match { it > 100 }) } returns User(101, "VIP", "vip@test.com")
        every { repository.findById(match { it <= 100 }) } returns null

        // WHEN & THEN
        assertNull(userService.getUserById(50))
        assertEquals("VIP", userService.getUserById(150)?.name)
    }
}
