# ServiceConfig
Spring Framework based Service Configuration Server. It runs a Spring Cloud Config Server (Spring Boot 4.1, Spring Cloud 2025.1, Java 25) on port 8888 and serves the yml files from the Git repository [cloudconfig](https://github.com/wlanboy/cloudconfig) to Spring clients.

Based on https://projects.spring.io/spring-cloud/ and https://github.com/spring-cloud-samples/configserver.

## Dependencies
At least: Java 25 and Maven 3.9

## Build Service Config
mvn package -DskipTests=true

## Run Service Config
### Environment variables

```bash
export KEYSTORE_PASSWORD=keystore
export KEYSTORE_SECRET=keystore
```

### KeyStores
```bash
keytool -genkeypair \
  -alias serviceconfig \
  -keyalg RSA \
  -keysize 2048 \
  -keystore ./serviceconfig.jks \
  -storepass "$KEYSTORE_PASSWORD" \
  -keypass "$KEYSTORE_SECRET" \
  -validity 3650 \
  -dname "CN=serviceconfig, OU=IT, O=YourCompany, L=YourCity, S=YourState, C=DE"
```

The server reads the keystore from `/serviceconfig/serviceconfig.jks` (`encrypt.keyStore.location` in `bootstrap.properties`). Copy the generated file there or mount the directory into the container.

#### Config repository
`application.yml` sets the git repo that holds all yml files. It points to https://github.com/wlanboy/cloudconfig, branch `main` (`spring.cloud.config.server.git.uri` and `default-label`). There is no `CONFIG_LOCATION` variable. To use another repository, change `application.yml` or set `SPRING_CLOUD_CONFIG_SERVER_GIT_URI`.

#### Port
The server listens on port 8888. The environment variable `PORT` overrides it.

### Windows
java -jar target\serviceconfig-0.1.1-SNAPSHOT.jar

### Linux
java -jar target/serviceconfig-0.1.1-SNAPSHOT.jar

## Docker build
docker build -t serviceconfig:latest .

## Docker run
- docker run --name serviceconfig -m 256M -d -p 8888:8888 -e KEYSTORE_PASSWORD=$KEYSTORE_PASSWORD -e KEYSTORE_SECRET=$KEYSTORE_SECRET -v /tmp:/tmp -v /serviceconfig:/serviceconfig --restart unless-stopped serviceconfig:latest

## Metrics
`src/main/resources/bootstrap.properties` exposes the actuator endpoints `prometheus`, `health`, `info` and `metrics`. [Metrics.md](Metrics.md) explains why `application.yml` disables the metric `spring.cloud.config.environment`.
