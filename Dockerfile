# Usar imagen base de Maven para build
FROM maven:3.8-openjdk-17-slim AS build

# Establecer directorio de trabajo
WORKDIR /app

# Copiar archivos de configuración de Maven
COPY pom.xml .

# Descargar dependencias (cache layer)
RUN mvn dependency:go-offline -B

# Copiar código fuente
COPY src ./src

# Compilar y empaquetar la aplicación
RUN mvn clean package -DskipTests

# Usar imagen base de Tomcat para runtime
FROM tomcat:9.0-jdk17-openjdk-slim

# Remover aplicaciones por defecto de Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar el WAR generado al directorio webapps de Tomcat
COPY --from=build /app/target/TP2-ConstruccionSoftware-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war

# Exponer puerto 8080
EXPOSE 8080

# Comando para ejecutar Tomcat
CMD ["catalina.sh", "run"]