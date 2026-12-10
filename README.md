# AssetFlow

Asset management application built with Java, Spring Boot, Thymeleaf and MySQL.

## Local configuration

The application connects to the `assetflow_db` MySQL database. Set `DB_USERNAME` and `DB_PASSWORD` in your local environment.

The first-run administrator account is created only when the configured username does not already exist. Set `APP_ADMIN_USERNAME` (optional; defaults to `admin`) and **APP_ADMIN_PASSWORD** before starting the application. Use a strong, unique password. The password is not stored in this repository.

Import the database SQL file separately if you need the sample schema/data. Do not commit credentials or local `.env` files.
