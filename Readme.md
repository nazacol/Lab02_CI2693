Laboratorio 2 - Sudoku 

Nombre: Nazareth Colmenares
Carnet: 20-10017

Descripción del Laboratorio

Este programa resuelve puzzles de Sudoku de 9x9 utilizando la técnica de Backtracking implementada en Kotlin. El tablero se representa como una cadena de 81 caracteres (dígitos del 1 al 9 para celdas llenas, '0' para celdas vacías) y la solución se imprime en el mismo formato.

El programa recibe la cadena como argumento de línea de comandos y:
- Imprime la solución si existe
- Imprime "NOSOLUTION" si el Sudoku no tiene solución válida

El programa implementa backtracking siguiendo la estructura del pseudocódigo visto en clase:

1. Buscar celda vacía: Se recorre el tablero de 81 posiciones hasta encontrar un '0'
2. Probar números: Para cada celda vacía, se intentan números del '1' al '9'
3. Validar: Antes de colocar un número, se verifica que sea válido
4. Colocar y recursión: Si es válido, se coloca y se llama recursivamente para resolver el resto
5. Retroceder: Si la recursión no encuentra solución, se deshace el cambio y se prueba el siguiente número
6. Solución: Cuando no quedan celdas vacías, se retorna el tablero completo

Condiciones de Poda

Para que el programa termine en tiempo razonable, implemente tres validaciones en la función `esValido()`:

- Poda por fila: Verifica que el número no exista en la misma fila
- Poda por columna: Verifica que el número no exista en la misma columna
- Poda por subcuadrícula 3x3: Verifica que el número no exista en su bloque de 3x3

Estas condiciones eliminan ramas completas del árbol de búsqueda que no pueden llevar a soluciones válidas, reduciendo la complejidad de 9^81 a un número manejable en la práctica.
