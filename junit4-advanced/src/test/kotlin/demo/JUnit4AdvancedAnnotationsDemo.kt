package demo

import org.junit.*
import org.junit.Assert.*
import org.junit.rules.*
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              JUNIT 4 ADVANCED ANNOTATIONS — ДЕМОНСТРАЦИЯ                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Продвинутые возможности аннотаций JUnit 4                                   ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
class JUnit4AdvancedAnnotationsDemo {
    /*
     * ┌──────────────────────────────────────────────────────────────────────────┐
     * │                        ОГЛАВЛЕНИЕ                                        │
     * ├──────────────────────────────────────────────────────────────────────────┤
     * │  1. @Before / @After — выполняется перед/после КАЖДОГО теста             │
     * │  2. @BeforeClass / @AfterClass — выполняется ОДИН РАЗ для класса         │
     * │  3. @Test(expected) — ожидание исключения                                │
     * │  4. @Test(timeout) — таймаут теста                                       │
     * │  5. @Ignore — пропуск теста                                              │
     * │  6. @Rule — правила для тестов                                           │
     * │  7. @ClassRule — правила уровня класса                                   │
     * │  8. Assume — условное выполнение                                         │
     * └──────────────────────────────────────────────────────────────────────────┘
     */

    // ════════════════════════════════════════════════════════════════════════════
    // 1. @Before / @After
    // ════════════════════════════════════════════════════════════════════════════

    private var resource: StringBuilder? = null

    /**
     * @Before — выполняется ПЕРЕД КАЖДЫМ тестом.
     * Используется для инициализации тестовых данных.
     */
    @Before
    fun setUp() {
        resource = StringBuilder("initialized")
        println("[@Before] setUp() - выполнено перед тестом")
    }

    /**
     * @After — выполняется ПОСЛЕ КАЖДОГО теста (даже если тест упал).
     * Используется для очистки ресурсов.
     */
    @After
    fun tearDown() {
        resource = null
        println("[@After] tearDown() - выполнено после теста")
    }

    @Test
    fun `демонстрация Before и After`() {
        assertNotNull(resource)
        assertEquals("initialized", resource.toString())
        resource?.append(" - modified")
        println("[@Test] Тест выполнен, resource = $resource")
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. @BeforeClass / @AfterClass (в companion object для Kotlin)
    // ════════════════════════════════════════════════════════════════════════════

    companion object {
        private var expensiveResource: String? = null

        /**
         * @BeforeClass — выполняется ОДИН РАЗ перед всеми тестами класса.
         * Должен быть static (в Kotlin — в companion object с @JvmStatic).
         * Используется для дорогой инициализации (БД, сетевые соединения).
         */
        @BeforeClass
        @JvmStatic
        fun setUpClass() {
            expensiveResource = "expensive connection"
            println("\n[@BeforeClass] setUpClass() - выполнено ОДИН РАЗ перед всеми тестами")
        }

        /**
         * @AfterClass — выполняется ОДИН РАЗ после всех тестов класса.
         */
        @AfterClass
        @JvmStatic
        fun tearDownClass() {
            expensiveResource = null
            println("[@AfterClass] tearDownClass() - выполнено ОДИН РАЗ после всех тестов\n")
        }
    }

    @Test
    fun `демонстрация BeforeClass`() {
        assertNotNull(expensiveResource)
        assertEquals("expensive connection", expensiveResource)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. @Test(expected) — ОЖИДАНИЕ ИСКЛЮЧЕНИЯ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @Test(expected = ...) — тест проходит, если выбрасывается указанное исключение.
     */
    @Test(expected = IllegalArgumentException::class)
    fun `expected - тест ожидает IllegalArgumentException`(): Unit = throw IllegalArgumentException("Expected exception")

    @Test(expected = NullPointerException::class)
    fun `expected - тест ожидает NullPointerException`() {
        val nullString: String? = null
        nullString!!.length // Выбросит NPE
    }

    @Test(expected = ArithmeticException::class)
    fun `expected - деление на ноль`() {
        @Suppress("DIVISION_BY_ZERO")
        val result = 1 / 0
        println(result)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. @Test(timeout) — ТАЙМАУТ ТЕСТА
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @Test(timeout = ...) — тест падает, если выполняется дольше указанного времени (мс).
     */
    @Test(timeout = 1000)
    fun `timeout - тест должен выполниться менее чем за 1 секунду`() {
        Thread.sleep(100) // 100мс — укладываемся в 1 секунду
        assertTrue(true)
    }

    // Этот тест упадёт по таймауту (закомментирован для демонстрации)
    // @Test(timeout = 100)
    // fun `timeout - этот тест упадёт по таймауту`() {
    //     Thread.sleep(500)  // 500мс > 100мс — таймаут!
    // }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. @Ignore — ПРОПУСК ТЕСТА
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @Ignore — пропускает тест. Можно указать причину.
     */
    @Ignore("Тест временно отключен — ожидаем исправления бага JIRA-123")
    @Test
    fun `ignored - этот тест пропущен`() {
        fail("Этот код не должен выполняться")
    }

    @Ignore
    @Test
    fun `ignored - без причины`() {
        fail("Тоже пропущен")
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 6. @Rule — ПРАВИЛА ДЛЯ ТЕСТОВ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * TemporaryFolder — создаёт временную папку, которая удаляется после теста.
     */
    @Rule
    @JvmField
    val tempFolder = TemporaryFolder()

    @Test
    fun `TemporaryFolder - работа с временными файлами`() {
        // Создаём временный файл
        val file = tempFolder.newFile("test.txt")
        file.writeText("Hello, JUnit!")

        assertTrue(file.exists())
        assertEquals("Hello, JUnit!", file.readText())

        // Создаём временную папку
        val folder = tempFolder.newFolder("subfolder")
        assertTrue(folder.isDirectory)

        println("Temp folder: ${tempFolder.root.absolutePath}")
        // После теста всё будет автоматически удалено!
    }

    /**
     * ExpectedException — более гибкая проверка исключений.
     */
    @Rule
    @JvmField
    val thrown: ExpectedException = ExpectedException.none()

    @Test
    fun `ExpectedException - проверка типа и сообщения`() {
        thrown.expect(IllegalStateException::class.java)
        thrown.expectMessage("Invalid state")

        throw IllegalStateException("Invalid state: something went wrong")
    }

    @Test
    fun `ExpectedException - проверка cause`() {
        thrown.expect(RuntimeException::class.java)
        thrown.expectCause(org.hamcrest.CoreMatchers.isA(IllegalArgumentException::class.java))

        throw RuntimeException("Wrapper", IllegalArgumentException("Root cause"))
    }

    /**
     * Timeout Rule — глобальный таймаут для всех тестов в классе.
     */
    @Rule
    @JvmField
    val globalTimeout: Timeout = Timeout(5, TimeUnit.SECONDS)

    @Test
    fun `Timeout Rule - все тесты ограничены 5 секундами`() {
        Thread.sleep(100)
        assertTrue(true)
    }

    /**
     * TestName — получение имени текущего теста.
     */
    @Rule
    @JvmField
    val testName = TestName()

    @Test
    fun `TestName - получение имени теста`() {
        println("Выполняется тест: ${testName.methodName}")
        assertTrue(testName.methodName.contains("TestName"))
    }

    /**
     * ErrorCollector — сбор нескольких ошибок в одном тесте.
     */
    @Rule
    @JvmField
    val collector = ErrorCollector()

    @Test
    fun `ErrorCollector - сбор нескольких ошибок`() {
        // Все проверки выполнятся, ошибки соберутся в конце
        collector.checkThat("первая проверка", 1 + 1, org.hamcrest.CoreMatchers.equalTo(2))
        collector.checkThat("вторая проверка", "hello".length, org.hamcrest.CoreMatchers.equalTo(5))
        // collector.checkThat("эта упадёт", 1, org.hamcrest.CoreMatchers.equalTo(2))

        println("ErrorCollector позволяет продолжить тест после первой ошибки")
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 8. Assume — УСЛОВНОЕ ВЫПОЛНЕНИЕ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * Assume — пропускает тест (не падает!), если условие не выполнено.
     * Полезно для тестов, зависящих от окружения.
     */
    @Test
    fun `Assume - тест только для Linux`() {
        Assume.assumeTrue(
            "Тест только для Linux",
            System.getProperty("os.name").lowercase().contains("linux"),
        )

        println("Этот код выполнится только на Linux")
        assertTrue(true)
    }

    @Test
    fun `Assume - тест пропускается если условие false`() {
        Assume.assumeFalse(
            "Пропускаем если Java версия < 11",
            System.getProperty("java.version").startsWith("1."),
        )

        println("Выполняется на Java 11+")
        assertTrue(true)
    }

    @Test
    fun `Assume - assumeNotNull`() {
        val envVar = System.getenv("SOME_OPTIONAL_VAR")
        Assume.assumeNotNull(envVar)

        // Этот код выполнится только если переменная окружения установлена
        println("SOME_OPTIONAL_VAR = $envVar")
    }

    @Test
    fun `Assume - assumeThat с матчером`() {
        val javaVersion = Runtime.version().feature()
        Assume.assumeThat(javaVersion, org.hamcrest.CoreMatchers.`is`(org.hamcrest.Matchers.greaterThanOrEqualTo(11)))

        println("Java version >= 11: $javaVersion")
    }
}
