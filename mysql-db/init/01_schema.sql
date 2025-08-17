-- Crea la base si no existe
CREATE DATABASE IF NOT EXISTS algodaily
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;

USE algodaily;

-- Crea la tabla algorithms
CREATE TABLE IF NOT EXISTS algorithms (
                                          id INT AUTO_INCREMENT PRIMARY KEY,
                                          title VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    known BOOLEAN NOT NULL DEFAULT FALSE,
    last_practice TIMESTAMP NULL
    );
