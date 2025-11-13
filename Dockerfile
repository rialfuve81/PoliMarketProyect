# ============================================
# Etapa 1: Compilación del proyecto con Maven
# ============================================
FROM maven:3.9.9-eclipse-temurin-17 AS build

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiar archivos de configuración y código fuente
COPY pom.xml .
COPY src ./src

# Compilar el proyecto sin ejecutar tests
RUN mvn clean package -DskipTests

# ============================================
# Etapa 2: Ejecución del .jar en una imagen ligera
# ============================================
FROM eclipse-temurin:17-jdk-alpine

# Directorio donde se ejecutará la app
WORKDIR /app

# Copiamos el JAR desde la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Exponemos el puerto del servidor Spring Boot
EXPOSE 8080

# Variable de entorno opcional (mejor manejo de encoding)
ENV JAVA_TOOL_OPTIONS="-Dfile.encoding=UTF-8"

# Comando que ejecuta la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]