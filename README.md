# Hello Serverless - AWS Lambda con Java 17

Este proyecto implementa una función **AWS Lambda** utilizando **Java 17** y el **Serverless Framework**. El objetivo es demostrar la creación, compilación y prueba local de una arquitectura "Serverless" robusta y limpia.

## 📋 Información del Estudiante
* **Institución:** Universidad de las Américas (UDLA)
* **Materia:** Ingeniería de Software / Computación en la Nube

## 🛠️ Tecnologías Utilizadas
* **Framework:** Serverless Framework V4
* **Lenguaje:** Java 17 (OpenJDK Temurin)
* **Build Tool:** Maven 3.x
* **Cloud Provider:** AWS (Simulación local)

## 🚀 Pre-requisitos
Para ejecutar este proyecto necesitas tener instalado:
1.  **Java JDK 17** (Configurado en la variable de entorno `JAVA_HOME`).
2.  **Maven** (Para la compilación del proyecto).
3.  **Node.js & NPM** (Para ejecutar el Serverless Framework).

## ⚙️ Instalación y Compilación

### 1. Clonar o descargar el proyecto
Sitúate en la carpeta raíz del proyecto.

### 2. Instalar dependencias de Serverless
Si es la primera vez que lo corres, instala las librerías necesarias:

Bash

```npm install```
3. Compilar el Código Java
Antes de ejecutar la función, es necesario empaquetar el código Java en un archivo .jar. Ejecuta:

Bash

```mvn clean package```

Si la compilación es exitosa, verás el mensaje BUILD SUCCESS.

🧪 Pruebas Locales (Invocación Directa)
Para validar la lógica de la función sin necesidad de desplegar en la nube, utilizamos el comando de invocación local. Esto simula un evento de entrada real.

Ejecutar el siguiente comando en la terminal:

Bash

```npx serverless invoke local -f hello --data "{ \"queryStringParameters\": { \"name\": \"Kevin\" } }"```

📤 Salida Esperada
La consola devolverá un objeto JSON con el código de estado 200 y el mensaje personalizado:

JSON

{
    "statusCode": 200,
    "headers": {
        "Content-Type": "application/json"
    },
    "body": "{ \"message\": \"Hola Kevin desde Serverless Framework te saludo, me llamo Kevin\" }"
}


📂 Estructura del Proyecto
src/main/java: Código fuente de la función Lambda (Handler.java).

serverless.yml: Archivo de configuración de la infraestructura como código (IaC).

pom.xml: Gestión de dependencias Maven.