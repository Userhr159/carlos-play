# Carlos-Play API 🎬

Sistema backend robusto para la gestión de películas, diseñado con un enfoque en escalabilidad, mantenibilidad y capacidades de Inteligencia Artificial.

## 🚀 Tecnologías y Herramientas
* **Java 21** & **Spring Boot 3.5.9**
* **Arquitectura Hexagonal:** Clara separación entre el dominio, puertos y adaptadores.
* **Persistencia:** PostgreSQL con Spring Data JPA y migraciones automáticas.
* **IA Generativa:** Integración con **LangChain4j** utilizando el modelo `gpt-4o-mini` para sugerencias inteligentes.
* **Mapeo de Objetos:** MapStruct 1.6.3 para una conversión eficiente entre Entidades y DTOs.
* **Documentación:** OpenAPI / Swagger UI integrado.
* **Contenedores:** Docker & Docker Compose para el entorno de base de datos.

## 🏗️ Arquitectura
El proyecto sigue los principios de **Clean Architecture**, dividiéndose en:
- `domain`: Lógica de negocio pura (Entities, DTOs, Repository Interfaces).
- `persistence`: Implementación de la infraestructura de datos.
- `web`: Controladores REST y manejo global de excepciones.

## 🛠️ Configuración rápida
1. Clonar el repositorio.
2. Asegurarse de tener Docker corriendo.
3. Ejecutar el proyecto con el perfil de desarrollo:
   ```bash
   ./gradlew bootRun --args='--spring.profiles.active=dev'
   
