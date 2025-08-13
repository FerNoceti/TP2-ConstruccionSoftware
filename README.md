# TP2 - Construcción de Software

## 📋 Descripción
Aplicación web Java con formulario de registro de usuarios usando arquitectura MVC y servlets.

## 🛠️ Tecnologías
- **Backend**: Java Servlets, Maven
- **Frontend**: HTML5, JavaScript, TailwindCSS
- **Servidor**: Apache Tomcat
- **Containerización**: Docker

## 📁 Estructura
```
src/main/
├── java/
│   ├── controller/UserServlet.java
│   ├── model/Usuario.java
│   └── service/UsuarioService.java
└── webapp/
    ├── WEB-INF/web.xml
    └── index.html
```

## 🚀 Ejecución Rápida

### Opción 1: Docker Compose(Recomendado)
```bash
docker-compose up --build
```

### Opción 2: Maven
```bash
mvn clean compile
mvn tomcat7:run
```

### Opción 3: Docker 
```bash
docker build -t tp2-construccion-software .
docker run -p 8080:8080 tp2-construccion-software
```


## 🌐 Acceso
- **Maven**: http://localhost:8080/TP2-ConstruccionSoftware/
- **Docker**: http://localhost:8080/

## ✅ Funcionalidades
- Formulario de ingreso (nombre + email)
- Validación frontend y backend
- Respuestas JSON estructuradas
- Manejo de errores


## 🔧 Troubleshooting

### Puerto ocupado
```bash
# Windows
netstat -ano | findstr :8080

# Detener Docker
docker stop $(docker ps -q --filter ancestor=tp2-construccion-software)
```

### Problemas Docker
```bash
# Limpiar y reconstruir
docker system prune -f
docker build --no-cache -t tp2-construccion-software .
```

---
**Proyecto desarrollado para TP2 - Construcción de Software**
**Desarrollado por: Fernando José Noceti**