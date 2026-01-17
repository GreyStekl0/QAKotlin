package demo.services

/**
 * Сервис отправки email — используем для демонстрации spyk (частичного мока).
 */
open class EmailService {
    open fun sendEmail(
        to: String,
        subject: String,
        body: String,
    ): Boolean {
        // Реальная отправка email (в тестах не хотим этого делать)
        println("Sending email to $to: $subject")
        return true
    }

    open fun formatSubject(
        prefix: String,
        text: String,
    ): String = "[$prefix] $text"
}
