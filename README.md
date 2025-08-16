# Microservicio Optimizador de Inversiones

## Descripción
Microservicio que selecciona la combinación óptima de proyectos de inversión para maximizar la ganancia sin exceder el presupuesto.

## Ejecución

```bash
mvn clean install
mvn spring-boot:run
```
El backend quedará disponible en:
http://localhost:8085

## Ejecutar el Frontend (React)
## Requisitos previos
Tener Node.js y npm instalados.
## Abre una terminal y navega a la carpeta del frontend:
cd frontend
npm install
npm start
## El frontend estará disponible en:
http://localhost:3000 

## Probar la Aplicación

El frontend se comunica automáticamente con el backend en http://localhost:8085/optimizar.

## Ejecutar con Docker
docker build -t optimizador .
docker run -p 8085:8085 optimizador