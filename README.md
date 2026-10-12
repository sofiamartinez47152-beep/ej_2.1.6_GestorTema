# Ejercicio 2.1.6 - Gestor de Temas y Apariencia Visual
## Contexto del Problema
- Una aplicación de productividad permite alternar dinámicamente entre el tema visual claro y el tema oscuro. Todos los componentes de la interfaz gráfica distribuidos en diferentes vistas deben actualizar sus colores simultáneamente al cambiar la preferencia del usuario.
## Objetivo
- Manejar la propagación de estados globales de la interfaz mediante un punto centralizado de acceso.
### Requisitos funcionales:
* Mantener el estado actual del tema visual de la aplicación (Claro u Oscuro).
* Permitir cambiar el tema activo y consultar su valor desde cualquier vista o componente visual.
### Restricciones técnicas:
* La clase gestora de temas debe implementar el patrón Singleton asegurando que el estado visual no se fragmente entre diferentes vistas o ventanas.
* Los atributos de configuración de colores deben ser modificables únicamente a través de métodos controlados de la clase única.
# Salida por Consola
<img width="1073" height="392" alt="image" src="https://github.com/user-attachments/assets/6b0f0f46-22a6-4746-8dd3-1b768456ee20" />
