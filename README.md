# 📚 Implementación de Lista Doblemente Enlazada Circular con Arreglos

## Objetivo del Proyecto
El objetivo principal de este proyecto es demostrar la implementación de una **Lista Doblemente Enlazada Circular** utilizando un **arreglo (array)** como su base de almacenamiento. Se busca ilustrar cómo se pueden simular las características de una lista doblemente enlazada circular (conexión bidireccional y ciclo) en una estructura de memoria estática.

## Descripción General
Este programa de consola simula un sistema de gestión donde los elementos se organizan de manera que se puede acceder a ellos tanto hacia adelante como hacia atrás, y el último elemento se conecta con el primero, todo ello implementado sobre un arreglo. Las operaciones disponibles incluyen:
- **Insertar:** Agrega un nuevo elemento en el arreglo, en relación a un elemento de referencia (izquierda o derecha), manteniendo la lógica circular y doblemente enlazada.
- **Eliminar:** Remueve un elemento adyacente a un elemento de referencia (izquierda o derecha), reorganizando el arreglo y manteniendo la estructura circular.
- **Recorrer:** Muestra todos los elementos presentes en la lista, permitiendo el recorrido tanto desde el inicio hacia adelante como desde el final hacia atrás, partiendo desde un elemento de referencia.
- **Buscar:** Localiza un elemento por su nombre dentro del arreglo.

Este proyecto es un ejemplo avanzado de cómo se pueden emular estructuras de datos dinámicas complejas utilizando arreglos, aunque con las consideraciones de rendimiento asociadas a las operaciones de inserción y eliminación en arreglos.

## Estructura de Datos Principal
- **Lista Doblemente Enlazada Circular (simulada con Arreglo):** Aunque no es una lista doblemente enlazada circular tradicional con punteros, este proyecto simula su comportamiento utilizando un arreglo. Los elementos se almacenan contiguamente, y las operaciones de inserción y eliminación implican el desplazamiento de elementos para mantener la secuencia lógica y la circularidad.
- **Arreglo (Array):** Utilizado como el contenedor subyacente para almacenar los elementos, proporcionando acceso indexado y una capacidad predefinida.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto.
3.  Ejecuta la clase `Main.java` (que contiene el método `main`).
4.  Sigue las opciones del menú en la consola para interactuar con la implementación de la lista doblemente enlazada circular basada en arreglos.