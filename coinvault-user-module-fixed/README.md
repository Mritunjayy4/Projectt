
CoinVault - User Module (Module 1)
=================================

This is a minimal Spring Boot project implementing Module 1 (User Module):
- Signup (BCrypt password hashing)
- Login (email + password)
- Forgot password (simulated)

How to use
----------
1. Change MySQL credentials in src/main/resources/application.properties
2. Create database: `CREATE DATABASE coinvault_db;`
3. Import into your IDE (Eclipse/IntelliJ) as a Maven project.
4. Run `mvn spring-boot:run` or run the main application class `com.coinvault.CoinVaultApplication`

Notes
-----
- Password hashing uses BCrypt via spring-security-crypto.
- Password reset is simulated (no actual email sending). You can extend it by adding JavaMail.
- This is intentionally minimal so you can integrate it into your full project easily.
