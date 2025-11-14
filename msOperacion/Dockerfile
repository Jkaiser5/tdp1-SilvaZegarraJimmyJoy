# --- Etapa 1: Construcción (Build) ---
# Usamos una imagen de Maven con Java 17 para compilar el proyecto
FROM maven:3.8.5-openjdk-17 AS build

# Establecemos el directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiamos solo el pom.xml para descargar dependencias (esto acelera builds futuros)
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Copiamos el resto del código fuente
COPY src ./src

# Compilamos el proyecto y creamos el .jar
# Saltamos los tests para acelerar el build de Docker
RUN mvn clean package -DskipTests

# --- Etapa 2: Ejecución (Run) ---
# Usamos una imagen ligera de Java 17 solo para ejecutar
FROM eclipse-temurin:17-jre-focal

# Establecemos el directorio de trabajo
WORKDIR /app

# Copiamos el .jar compilado desde la etapa 'build'
# El * nos asegura que funcione sin importar la versión (ej. 0.0.1-SNAPSHOT)
COPY --from=build /app/target/msOperacion-*.jar app.jar

# Exponemos el puerto 87, que es el que tu app usa (según application.properties)
EXPOSE 87

# El comando para iniciar la aplicación cuando el contenedor arranque
ENTRYPOINT ["java", "-jar", "app.jar"]