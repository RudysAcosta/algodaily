# 🚀 Proyecto AlgoDaily con MySQL en Docker

Este archivo describe los pasos para levantar la base de datos en Docker y ejecutar la aplicación Java con Maven.

---

## 1. Clonar o entrar al proyecto
```bash
cd mysql-db/
```

## 2. Levantar la base de datos con Docker Compose
```bash
docker compose up -d
```

## 3. Verificar que la base se creó e insertó los datos iniciales
```bash
docker exec -it mysql-local mysql -uroot -psecret -D algodaily -e "SELECT COUNT(*) FROM algorithms;"
```
👉 Deberías ver `12` registros (6 algoritmos + sus versiones `(string)`).

## 4. Compilar el proyecto Java con Maven
Desde la raíz del proyecto Java (no dentro de mysql-db):
```bash
mvn clean compile
```

## 5. Ejecutar la aplicación
Si agregaste el `exec-maven-plugin` en el `pom.xml`:
```bash
mvn exec:java
```

## 6. Resultado esperado
La aplicación debería conectarse a la base de datos `algodaily` y mostrar los algoritmos guardados.

---

## Notas
- Usuario: `root`
- Password: `secret`
- Base de datos: `algodaily`
- Puerto expuesto: `3306`
- URL de conexión JDBC:
  ```
  jdbc:mysql://127.0.0.1:3306/algodaily?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
  ```