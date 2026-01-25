API Estudiantes - Proyecto Final POO
--

API REST desarrollada con **Spring Boot** para gestión de estudiantes (CRUD completo).


<img width="324" height="86" alt="image" src="https://github.com/user-attachments/assets/87ff3d93-8242-4ed0-aae4-54dcab0a2de5" />


## Link - Peticiones
https://proyectofinalspringboot-production.up.railway.app/api/estudiantes


## Endpoints `/api/estudiantes`
| Método | URL | Función |
|--------|-----|---------|
| `GET` | `/api/estudiantes` | Listar todos |
| `GET` | `/api/estudiantes/{id}` | Buscar por ID |
| `POST` | `/api/estudiantes` | Crear estudiante |
| `PUT` | `/api/estudiantes/{id}` | Actualizar |
| `DELETE` | `/api/estudiantes/{id}` | Eliminar |

## Postman Collection
Descargar
(API Estudiantes.postman_collection.json)

## INSTRUCCIONES PARA EJECUTAR

Descargar colección: postman-collection.json

Abrir Postman

File → Import → Seleccionar archivo JSON

Seleccionar colección "API Estudiantes"

Click en algun request (Verificar y modificar para realizar peticiones)

## Características
5 endpoints CRUD completos

Arquitectura Controller-Service-Repository

Validaciones (@NotBlank, @Email, @Min/@Max)

ControllerAdvice + errores

JPA + MySQL (Railway)

Despliegue automático GitHub → Railway

## Video demostrativo
https://youtu.be/F82TY6bgrO4 
