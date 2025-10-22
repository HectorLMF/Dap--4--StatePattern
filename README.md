# Práctica 3 - Informe: El patrón State aplicado a un Semáforo

**Autor:** Héctor Luís Mariño Fernández  
**Email:** Alu0100595604@ull.edu.es

---

## REPOSITORIO GIT DEL PROYECTO

[Enlace al repositorio](https://github.com/HectorLMF/DAP-P3-Pr-ctica-3--patr-n-m-todo-plantilla/tree/main)

---

## 1. Resumen Ejecutivo

El objetivo de esta práctica es desarrollar una aplicación Java con interfaz gráfica Swing que simula el funcionamiento de un semáforo, aplicando el patrón de diseño State. Cada estado del semáforo (rojo, ámbar, verde, verde acabándose) está modelado como una clase concreta, y el ciclo de estados se gestiona de forma automática. Además, se permite asociar un sonido personalizado a cada estado, que se reproduce únicamente durante la duración del mismo.

El diseño modular facilita la extensión y el mantenimiento, permitiendo añadir nuevos estados o modificar el comportamiento de cada uno de forma sencilla.

---

## 2. Descripción general

El sistema está compuesto por:
- Una jerarquía de estados (`TrafficLightState` y sus subclases) que encapsulan la lógica y la transición de cada luz del semáforo.
- Un contexto (`TrafficLightContext`) que mantiene el estado actual y gestiona los cambios de estado.
- Una interfaz gráfica Swing (`TrafficLightPanel`, `Main`) que representa visualmente el semáforo y controla el ciclo de vida de los estados.
- Soporte para sonidos personalizados: cada estado puede reproducir un archivo de sonido (ubicado en la carpeta `/sound`), que se detiene automáticamente al finalizar el estado.

El usuario puede personalizar los sonidos simplemente colocando archivos `.wav` en la carpeta `/sound` y configurando la ruta en el código.

---

## 3. Arquitectura — Visión General

La arquitectura sigue un modelo orientado a objetos y por capas:

- **Capa de Estados (`states`)**: Define la clase abstracta `TrafficLightState` y las implementaciones concretas para cada color/luz.
- **Capa de Lógica (`core`)**: Contiene el contexto (`TrafficLightContext`) que gestiona el ciclo de estados.
- **Capa de Interfaz (`ui`)**: Incluye la interfaz gráfica y el punto de entrada (`Main`).
- **Capa de Recursos**: Carpeta `/sound` para los archivos de audio personalizados.

El patrón principal es State, permitiendo que cada estado controle su transición y comportamiento, y facilitando la extensión del sistema.

---

## 4. Arquitectura: Diagramas UML

### Diagrama completo

![UML State Pattern](./uml/traffic_light_state_pattern.png)

- **TrafficLightState**: Clase abstracta base para los estados. Define la interfaz y la referencia al siguiente estado.
- **RedLightState, AmberLightState, GreenLightState, GreenEndingState**: Implementaciones concretas para cada luz.
- **TrafficLightContext**: Mantiene el estado actual y permite la transición.

### Sub-diagrama: TrafficLightState y transiciones

- Cada estado tiene una referencia explícita a su siguiente estado.
- El método `play(int ms)` reproduce el sonido solo durante la duración del estado.

---

## 5. Prestaciones y funcionamiento

- **Ciclo automático**: El semáforo cambia de estado automáticamente en el orden: Rojo → Ámbar → Verde → Verde acabándose → Rojo.
- **Interfaz visual**: Se muestra el semáforo con las luces encendidas según el estado.
- **Sonido configurable**: Cada estado puede reproducir un sonido personalizado (o beep por defecto) durante su duración.
- **Extensible**: Es sencillo añadir nuevos estados o modificar la lógica de transición.

---

## 6. Uso de herramientas Machine Learning

Durante el desarrollo se emplearon herramientas de IA (ChatGPT) para la generación de esqueletos de código, UML y prompts de diseño, siguiendo un enfoque de prompt engineering para acelerar la creación del framework y los algoritmos.

---

## 7. Tiempo Invertido VS Calculado

| Feature                                 | Tiempo estimado | Tiempo invertido | Notas |
|-----------------------------------------|-----------------|------------------|-------|
| Análisis del problema y diseño UML      | 10 min          | 7 min            | Breve repaso del patrón State y análisis del problema |
| Implementación del framework base       | 15 min          | 10 min           | Creación de la jerarquía de estados y contexto |
| Implementación de la interfaz gráfica   | 15 min          | 10 min           | Swing y lógica de ciclo automático |
| Implementación de sonidos               | 10 min          | 10 min           | Soporte para sonidos personalizados y beep |
| Pruebas y depuración                    | 5 min           | 5 min            | Ejecución y validación |
| **Total general**                       | **55 min**      | **42 min**       | |

---

## 8. Instrucciones de uso

1. Coloca los archivos de sonido `.wav` que desees en la carpeta `/sound` en la raíz del proyecto.
2. Ajusta las rutas de sonido en `Main.java` si es necesario.
3. Compila el proyecto:
   ```sh
   javac -d bin src/core/*.java src/states/*.java src/ui/*.java
   ```
4. Ejecuta la aplicación:
   ```sh
   java -cp bin ui.Main
   ```

---

## 9. Créditos

- Héctor Luís Mariño Fernández
- Universidad de La Laguna

