# QueLeDoy- E-Commerce App

## 📱 Descripción
Aplicación Android nativa en **Kotlin** que integra:
- ✅ Interfaz completa con Jetpack Compose
- ✅ Login y Registro de usuarios
- ✅ Catálogo de productos
- ✅ Carrito de compras
- ✅ Consumo de API externa (JSONPlaceholder)
- ✅ Tests unitarios >80% coverage
- ✅ APK firmado

---

## 👥 Integrantes
- **Nombre**: Fernando Carter, Julio Llauri, Fernanda Orellana
---

## 🎯 Funcionalidades Principales

### 1. **Autenticación**
- Registro de nuevos usuarios
- Login con correo y contraseña
- Persistencia de sesión

### 2. **Productos**
- Listado de todos los productos
- Detalle del producto
- Filtrado por categoría
- Búsqueda

### 3. **Carrito**
- Agregar/eliminar productos
- Actualizar cantidades
- Cálculo automático de total
- Vaciar carrito

### 4. **API Externa**
- Consumo de JSONPlaceholder
- Posts mostrados como reseñas de productos
- Comentarios descargables

---

## 🔌 Endpoints Utilizados

### **Backend Local (http://10.0.2.2:8080)**

#### Productos
```
GET  /api/v1/productos          → Obtener todos
GET  /api/v1/productos/{id}     → Obtener por ID
```

#### Usuarios
```
POST /api/v1/usuarios           → Registrar usuario
GET  /api/v1/usuarios/{id}      → Obtener usuario
```

### **API Externa (JSONPlaceholder)**
```
GET http://jsonplaceholder.typicode.com/posts          → Posts (reseñas)
GET http://jsonplaceholder.typicode.com/posts/{id}     → Post específico
GET http://jsonplaceholder.typicode.com/posts/{id}/comments → Comentarios
```

---

## 📸 Capturas del APK Firmado

<img width="1600" height="987" alt="image" src="https://github.com/user-attachments/assets/b69e9ad1-9781-43a9-ae28-d0bf230363cb" />


---

