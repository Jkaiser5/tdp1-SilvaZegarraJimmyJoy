# ============================
#   Etapa 1: Construcción
# ============================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos el archivo pom.xml y descargamos dependencias (cache óptima)
COPY pom.xml .

RUN mvn dependency:go-offline -B

# Copiamos el código fuente
COPY src ./src

# Compilamos el proyecto
RUN mvn clean package -DskipTests

# ============================
#   Etapa 2: Runtime
# ============================
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copiamos el JAR generado desde la etapa anterior
# Ajuste: Usar el nombre específico es más seguro que el comodín
COPY --from=build /app/target/msProducto-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 86

# Comando de inicio
ENTRYPOINT ["java", "-jar", "app.jar"]