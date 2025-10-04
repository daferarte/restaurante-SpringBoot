# imagen de trabajo
FROM maven:3.9.11-eclipse-temurin-21

# Establecer el directorio de trabajo
WORKDIR /app

# Copiamos Pom y descargamos dependencias
COPY pom.xml .
RUN mvn dependency:go-offline

# Copiamos el codigo fuente
COPY src ./src

# el nuevo comando para iniciar el app
ENTRYPOINT [ "mvn", "spring-boot:run" ]
