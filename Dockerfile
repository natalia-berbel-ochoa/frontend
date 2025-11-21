# Dockerfile de ejemplo para Frontend (Vaadin)

FROM eclipse-temurin:17-jdk

LABEL maintainer="Universidad Francisco de Vitoria"
LABEL description="Frontend Vaadin para Sistema Pokémon - P14"

RUN apt-get update && \
    apt-get install -y curl && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

# OJO: usa el nombre real del jar que has generado
COPY target/pokemon-frontend-1.0-SNAPSHOT.jar app.jar

RUN groupadd -r pokemon && useradd -r -g pokemon pokemon
RUN chown pokemon:pokemon /app
USER pokemon

EXPOSE 8080

ENV JAVA_OPTS="-Xmx768m -Xms512m"
ENV SPRING_PROFILES_ACTIVE=docker

# Puedes dejar esto si quieres, pero ya no es crítico:
ENV VAADIN_FRONTEND_HOTDEPLOY=false

# 🔴 IMPORTANTE: forzamos producción y desactivamos devmode con propiedades JVM
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Dvaadin.productionMode=true -Dvaadin.devmode.enabled=false -jar app.jar"]
