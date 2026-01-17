package demo

import demo.models.User
import demo.services.EmailService
import demo.services.UserRepository
import demo.services.UserService
import io.mockk.*
import io.mockk.impl.annotations.MockK
import io.mockk.impl.annotations.RelaxedMockK
import io.mockk.impl.annotations.SpyK
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Демонстрация аннотаций MockK:
 * - @MockK — создание мока
 * - @RelaxedMockK — создание relaxed мока
 * - @SpyK — создание spy
 * - MockKAnnotations.init() — инициализация аннотаций
 */
class MockkAnnotationsTest {
    // Аннотация @MockK создаёт мок (эквивалент mockk<UserRepository>())
    @MockK
    lateinit var repository: UserRepository

    // @RelaxedMockK — relaxed мок (не требует настройки every {})
    @RelaxedMockK
    lateinit var relaxedRepository: UserRepository

    // @SpyK — spy над реальным объектом
    @SpyK
    var emailService = EmailService()

    private lateinit var userService: UserService

    @Before
    fun setUp() {
        // ВАЖНО: инициализация аннотаций
        MockKAnnotations.init(this)
        userService = UserService(repository)
    }

    @After
    fun tearDown() {
        clearAllMocks()
    }

    // ============================================================
    // ИСПОЛЬЗОВАНИЕ @MockK
    // ============================================================

    @Test
    fun `@MockK - требует настройки every`() {
        // GIVEN: настраиваем поведение
        every { repository.findById(1) } returns User(1, "Alice", "alice@test.com")

        // WHEN
        val user = userService.getUserById(1)

        // THEN
        assertEquals("Alice", user?.name)
        verify { repository.findById(1) }
    }

    // ============================================================
    // ИСПОЛЬЗОВАНИЕ @RelaxedMockK
    // ============================================================

    @Test
    fun `@RelaxedMockK - работает без настройки`() {
        // GIVEN: relaxed мок не требует every {}
        val service = UserService(relaxedRepository)

        // WHEN: вызываем без настройки — не выбросит исключение
        val user = service.getUserById(1)
        val allUsers = service.getAllUsers()

        // THEN: relaxed возвращает "пустые" объекты или дефолты
        // Для non-primitive relaxed создаёт объект, а не null
        assertNotNull(user)  // relaxed mock создаёт User
        assertTrue(allUsers.isEmpty())
    }

    // ============================================================
    // ИСПОЛЬЗОВАНИЕ @SpyK
    // ============================================================

    @Test
    fun `@SpyK - реальные методы + возможность переопределения`() {
        // GIVEN: переопределяем только sendEmail с конкретными аргументами
        every { emailService.sendEmail("a@b.com", "Subj", "Body") } returns false

        // WHEN
        val formattedSubject = emailService.formatSubject("TEST", "Message") // реальный
        val sent = emailService.sendEmail("a@b.com", "Subj", "Body") // мокнутый

        // THEN
        assertEquals("[TEST] Message", formattedSubject) // реальная логика
        assertFalse(sent) // мокнутый ответ
    }

    // ============================================================
    // ДОПОЛНИТЕЛЬНО: confirmVerified и verifyAll
    // ============================================================

    @Test
    fun `confirmVerified - проверяем что все вызовы верифицированы`() {
        // GIVEN
        every { repository.findById(1) } returns User(1, "Test", "test@test.com")

        // WHEN
        userService.getUserById(1)

        // THEN: убеждаемся, что верифицировали ВСЕ вызовы мока
        verify { repository.findById(1) }
        confirmVerified(repository) // если есть невалифицированные вызовы — тест упадёт
    }

    @Test
    fun `verifyAll - все вызовы в одном блоке`() {
        // GIVEN
        every { repository.findById(any()) } returns User(1, "User", "user@test.com")
        every { repository.delete(any()) } returns true

        // WHEN
        userService.getUserById(1)
        userService.deleteUser(1)

        // THEN: verifyAll проверяет что именно эти вызовы были (и никаких других)
        verifyAll {
            repository.findById(1)
            repository.findById(1) // deleteUser тоже вызывает findById
            repository.delete(1)
        }
    }
}
