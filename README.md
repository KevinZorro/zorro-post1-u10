# Productos Service — Análisis SonarQube

## Estado inicial del análisis

| Categoría        | Cantidad | Rating |
|-----------------|----------|--------|
| Bugs            | 1        | C      |
| Vulnerabilidades| 0        | A      |
| Code Smells     | 4        | A      |
| Cobertura       | 2.8%     | —      |

## Hallazgos principales identificados

### Bug 1: Retorno de null en método buscar()
- Archivo: ProductoService.java, línea 38
- Descripción: El método `buscar(Long id)` retorna `null` cuando el producto no existe mediante `orElse(null)`. Cualquier cliente que invoque este método sin verificar el resultado puede lanzar una `NullPointerException` en tiempo de ejecución, ya que el contrato del método no indica explícitamente que puede retornar null.
- Severidad: Major

### Code Smell 1: Inyección de dependencias por campo (@Autowired)
- Archivo: ProductoService.java, línea 14
- Descripción: El repositorio se inyecta mediante `@Autowired` sobre el campo en lugar de usar inyección por constructor. SonarQube advierte "Remove this field injection and use constructor injection instead." La inyección por campo impide declarar el campo como `final` y dificulta las pruebas unitarias al requerir contexto de Spring o reflexión.

### Code Smell 2: Parámetros no utilizados en procesarProducto()
- Archivo: ProductoService.java, línea 19
- Descripción: Los parámetros `cat`, `activo` y `proveedor` del método `procesarProducto` nunca se usan dentro del cuerpo del método. SonarQube advierte "Remove these unused method parameters". Esto genera confusión sobre la interfaz del método y viola el principio de diseño mínimo.

### Code Smell 3: Método con alta complejidad ciclomática
- Archivo: ProductoService.java, línea 19
- Descripción: El método `procesarProducto` concentra múltiples validaciones con ramas `if/else-if` anidadas, elevando la complejidad ciclomática por encima del umbral recomendado de 10. Esto indica que el método tiene demasiadas responsabilidades y debería dividirse en métodos especializados con responsabilidad única.

### Code Smell 4: Lógica de negocio en entidad JPA
- Archivo: Producto.java, línea 16
- Descripción: El método `getEstado()` implementa lógica de negocio directamente dentro de la entidad JPA. Las entidades deben ser contenedores de datos; la lógica de clasificación de stock corresponde a la capa de servicio o a un objeto de dominio especializado (Value Object).

## Capturas del dashboard

![Dashboard SonarQube](docs/sonar-dashboard.png)
![Detalle Bugs](docs/sonar-bug1.png)
![Detalle Bugs](docs/sonar-bug2.png)