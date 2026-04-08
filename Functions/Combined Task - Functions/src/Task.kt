// 1. Single-expression функція з параметрами за замовчуванням
fun formatUser(
    login: String,
    domain: String = "example.com",
    isActive: Boolean = true
) = "[${login}@${domain}] - Active: $isActive"

// 2. Виклик з використанням іменованого аргументу
fun testUser(): String {
    return formatUser("admin", isActive = false)
}