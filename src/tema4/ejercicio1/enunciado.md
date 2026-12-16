# Incidencias de un Ayuntamiento

## Clase Incidencia
### Atributos
- int id
- String descripcion
- Enum prioridad (ALTA, MEDIA, BAJA)
- boolean abierta

### Miembro de clase
- int contadorIncidencias = 0
- int incidenciasAbiertas = 0 

### Constante de clase
- String PRIORIDAD_POR_DEFECTO -> MEDIA

### Constructores
- Incidencia(descripcion)
- Incidencia(descripcion, prioridad)

Incrementan los dos contadores, el de incidencias
y el de incidencias abiertas

### Getters
- id, descripcion, prioridad, abierta

### Setters
- descripcion, prioridad, abierta

### ToString

### Métodos
- cerrar() -> si está abierta la cierra
Decrementa el contador de incidencias abiertas