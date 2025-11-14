PoliMarketProyect
Sistema de gestión de productos, vendedores y operaciones comerciales (Spring Boot)

PoliMarketProyect es una aplicación desarrollada en Java 17 + Spring Boot, creada para gestionar vendedores, productos y operaciones comerciales dentro de una organización. Incluye funcionalidades para registrar vendedores, consultar productos, administrar inventarios y facilitar operaciones comerciales internas.

🚀 Tecnologías utilizadas

Java 17

Spring Boot 3.x

Spring Web

Firestore (si aplica)

Maven

Git + GitHub

Docker (opcional)

📂 Estructura del Proyecto

<img width="306" height="260" alt="image" src="https://github.com/user-attachments/assets/2d731549-cb31-40b3-92f3-4274bb0a9971" />


⚙️ Configuración del proyecto
1️⃣ Clonar el repositorio
git clone https://github.com/rialfuve81/PoliMarketProyect.git
cd PoliMarketProyect

2️⃣ Configurar variables de entorno

Este proyecto utiliza un archivo de configuración local que NO se sube al repositorio:

src/main/resources/application.properties


Debes crear uno propio basado en:

application.properties.example
Ejecutar el proyecto
Desde la línea de comandos
mvn spring-boot:run

O generando el .jar
mvn clean package
java -jar target/PoliMarketProyect-0.0.1-SNAPSHOT.jar

🧪 Endpoints principales (ejemplo)
Método	Endpoint	Descripción

<img width="364" height="100" alt="image" src="https://github.com/user-attachments/assets/6ec62050-68a6-43dd-b98c-fef41abb2710" />

Autenticación

El sistema utiliza un token generado automáticamente para vendedores cuando son registrados.

🧱 Construcción del contenedor Docker (si lo usas)
docker build -t polimarket .
docker run -p 8080:8080 polimarket
