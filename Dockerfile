
# Stage 1: Build
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /build

# Copier le fichier Maven
COPY pom.xml .

# Télécharger les dépendances
RUN mvn -B dependency:go-offline

# Copier le code source
COPY src ./src

# Compiler et générer le JAR
RUN mvn -B clean package -DskipTests


# Stage 2: Runtime
FROM eclipse-temurin:21-jre-jammy AS runtime

WORKDIR /app

# Créer un utilisateur non privilégié
RUN useradd --system --uid 10001 appuser

# Copier le JAR depuis le premier stage
COPY --from=build --chown=10001:10001 /build/target/*.jar /app/app.jar

USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
