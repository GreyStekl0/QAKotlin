package demo

import demo.models.User
import demo.services.EmailService
import demo.services.UserRepository
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.spyk
import io.mockk.verify
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Демонстрация продвинутых возможностей MockK:
 * - slot/capture — захват аргументов
 * - relaxed mocks — автоматические ответы
 * - spyk — частичный мок (реальный объект + мок)
 * - answers — динамические ответы
 */
class MockkAdvancedTest {
    @After
    fun tearDown() {
        clearAllMocks()
    }

    // ============================================================
    // 1. SLOT И CAPTURE — захват аргументов
    // ============================================================

    @Test
    fun `slot - захватываем аргумент для проверки`() {
        // GIVEN: создаём slot для захвата User
        val userSlot = slot<User>()
        val repository: UserRepository = mockk()

        // capture(slot) захватит переданный аргумент
        every { repository.save(capture(userSlot)) } answers { userSlot.captured }

        // WHEN
        val savedUser = repository.save(User(1, "Captured", "captured@test.com"))

        // THEN: проверяем захваченное значение
        assertTrue(userSlot.isCaptured)
        assertEquals("Captured", userSlot.captured.name)
        assertEquals("captured@test.com", userSlot.captured.email)
        assertEquals(savedUser, userSlot.captured)
    }

    @Test
    fun `mutableListOf - захватываем несколько вызовов`() {
        // GIVEN: для множественных вызовов используем MutableList
        val capturedIds = mutableListOf<Long>()
        val repository: UserRepository = mockk()

        every { repository.findById(capture(capturedIds)) } returns null

        // WHEN: несколько вызовов
        repository.findById(1)
        repository.findById(5)
        repository.findById(10)

        // THEN: все аргументы захвачены
        assertEquals(listOf(1L, 5L, 10L), capturedIds)
    }

    // ============================================================
    // 2. RELAXED MOCKS — автоматические ответы по умолчанию
    // ============================================================

    @Test
    fun `relaxed mock - автоматически возвращает значения по умолчанию`() {
        // GIVEN: relaxed мок автоматически возвращает "разумные" значения
        // Для примитивов: 0, false, пустые коллекции
        // Для объектов: relaxed создаёт "пустые" объекты с дефолтными значениями
        val repository: UserRepository = mockk(relaxed = true)

        // WHEN: вызываем методы без настройки every {}
        val user = repository.findById(1) // relaxed вернёт объект (не null!)
        val deleted = repository.delete(1) // вернёт false (Boolean default)
        val allUsers = repository.findAll() // вернёт пустой список

        // THEN
        // ВАЖНО: relaxed mock для non-primitive возвращает relaxed объект, а не null!
        assertNotNull(user) // relaxed mock создал User с дефолтными значениями
        assertFalse(deleted)
        assertTrue(allUsers.isEmpty())
    }

    @Test
    fun `relaxUnitFun - расслабляем только Unit функции`() {
        // GIVEN: интерфейс с Unit методом
        val logger: Logger = mockk(relaxUnitFun = true)

        // WHEN: Unit методы не требуют настройки
        logger.log("message") // не выбросит исключение

        // THEN: можем проверить вызов
        verify { logger.log("message") }
    }

    interface Logger {
        fun log(message: String)
    }

    // ============================================================
    // 3. SPYK — частичный мок (spy)
    // ============================================================

    @Test
    fun `spyk - вызывает реальные методы по умолчанию`() {
        // GIVEN: spyk оборачивает реальный объект
        val emailService = spyk(EmailService())

        // WHEN: вызываем реальный метод
        val subject = emailService.formatSubject("INFO", "Hello")

        // THEN: реальная логика выполнилась
        assertEquals("[INFO] Hello", subject)
    }

    @Test
    fun `spyk - можно переопределить отдельные методы`() {
        // GIVEN: создаём spy и переопределяем sendEmail с конкретными аргументами
        val emailService = spyk(EmailService())

        // Переопределяем sendEmail для конкретных аргументов
        every { emailService.sendEmail("test@test.com", "Subject", "Body") } returns false

        // WHEN
        val sent = emailService.sendEmail("test@test.com", "Subject", "Body")
        val subject = emailService.formatSubject("WARN", "Alert") // реальный метод

        // THEN
        assertFalse(sent) // мокнутый ответ
        assertEquals("[WARN] Alert", subject) // реальная логика

        // Проверяем, что sendEmail был вызван
        verify { emailService.sendEmail("test@test.com", "Subject", "Body") }
    }

    // ============================================================
    // 4. ANSWERS — динамические ответы
    // ============================================================

    @Test
    fun `answers - динамический ответ на основе аргументов`() {
        // GIVEN
        val repository: UserRepository = mockk()

        // answers позволяет вычислять ответ динамически
        every { repository.findById(any()) } answers {
            val id = firstArg<Long>()
            if (id > 0) User(id, "User$id", "user$id@test.com") else null
        }

        // WHEN & THEN
        assertEquals("User1", repository.findById(1)?.name)
        assertEquals("User42", repository.findById(42)?.name)
        assertNull(repository.findById(-1))
    }

    @Test
    fun `returnsMany - последовательные ответы`() {
        // GIVEN
        val repository: UserRepository = mockk()

        // Каждый последующий вызов вернёт следующее значение из списка
        every { repository.findById(1) } returnsMany
            listOf(
                User(1, "First", "first@test.com"),
                User(1, "Second", "second@test.com"),
                null,
            )

        // WHEN & THEN: каждый вызов возвращает следующее значение
        assertEquals("First", repository.findById(1)?.name)
        assertEquals("Second", repository.findById(1)?.name)
        assertNull(repository.findById(1))
    }

    @Test
    fun `andThen - цепочка ответов`() {
        // GIVEN
        val repository: UserRepository = mockk()

        every { repository.delete(any()) } returns true andThen false andThen true

        // WHEN & THEN
        assertTrue(repository.delete(1)) // первый вызов
        assertFalse(repository.delete(1)) // второй вызов
        assertTrue(repository.delete(1)) // третий вызов
    }

    // ============================================================
    // 5. ИСКЛЮЧЕНИЯ
    // ============================================================

    @Test(expected = RuntimeException::class)
    fun `throws - мок выбрасывает исключение`() {
        // GIVEN
        val repository: UserRepository = mockk()
        every { repository.findById(any()) } throws RuntimeException("Database error!")

        // WHEN — выбросит исключение
        repository.findById(1)
    }
}
