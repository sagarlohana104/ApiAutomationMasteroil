FROM maven:3.9.4-eclipse-temurin-17

WORKDIR /app

# Copy local Maven cache
COPY .m2 /root/.m2

# Copy the project files
COPY . .

# Build using offline mode
RUN mvn clean package -DskipTests -o

ENTRYPOINT ["mvn", "test", "-Dtest=NeuconnectRunner", "-o"]

