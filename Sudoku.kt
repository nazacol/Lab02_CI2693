fun main(args: Array<String>) {
    if (args.size != 1) {
        println("NOSOLUTION")
        return
    }
    
    val boardInput = args[0]
    
    // Validar entrada
    if (boardInput.length != 81 || !boardInput.all { it.isDigit() }) {
        println("NOSOLUTION")
        return
    }
    
    val board = boardInput.toCharArray()
    
    // Sols = BT(Primero(P))
    val sols = BT(Primero(board))
    
    if (sols.isNotEmpty()) {
        println(String(sols.first()))
    } else {
        println("NOSOLUTION")
    }
}

// Primero(P): Inicializa la raíz, inicio de la búsqueda
fun Primero(board: CharArray): Estado {
    return Estado(board.copyOf(), 0)  // Empezamos desde la primera celda
}

// BT(v: Solución): Soluciones Finales
fun BT(v: Estado): List<CharArray> {
    var sols = emptyList<CharArray>()
    
    // if EsSolucion(P, v) then Sols = {v}
    if (EsSolucion(v)) {
        sols = listOf(v.board.copyOf())
        return sols
    }
    
    // for a in ObtenerAcciones(v) do
    for (a in ObtenerAcciones(v)) {
        // v' = Aplicar(v, a)
        val vPrima = Aplicar(v, a)
        
        // Sols = Sols ∪ BT(v')
        sols = sols + BT(vPrima)
        
        // Si ya encontramos una solución, podemos detenernos
        if (sols.isNotEmpty()) {
            break
        }
    }
    
    return sols
}

// Clase para representar el estado actual
data class Estado(val board: CharArray, val posicion: Int)

// EsSolucion: Verifica si estamos en un nodo éxito
fun EsSolucion(estado: Estado): Boolean {
    // Es solución si hemos llegado a la posición 81 (más allá del tablero)
    // o si no hay más celdas vacías
    return estado.posicion == 81 || !estado.board.contains('0')
}

// ObtenerAcciones: Acciones aplicables en estado actual
fun ObtenerAcciones(estado: Estado): List<Char> {
    val acciones = mutableListOf<Char>()
    
    // Si ya terminamos, no hay acciones
    if (estado.posicion >= 81) {
        return acciones
    }
    
    // Encontrar la siguiente celda vacía desde la posición actual
    var pos = estado.posicion
    while (pos < 81 && estado.board[pos] != '0') {
        pos++
    }
    
    // Si encontramos una celda vacía, probamos números del 1 al 9
    if (pos < 81 && estado.board[pos] == '0') {
        for (num in '1'..'9') {
            if (esValido(estado.board, pos, num)) {
                acciones.add(num)
            }
        }
    }
    
    return acciones
}

// Aplicar: Aplica la acción y crea nuevo estado
fun Aplicar(estado: Estado, accion: Char): Estado {
    val nuevoBoard = estado.board.copyOf()
    
    // Encontrar la siguiente celda vacía
    var pos = estado.posicion
    while (pos < 81 && nuevoBoard[pos] != '0') {
        pos++
    }
    
    if (pos < 81) {
        nuevoBoard[pos] = accion
        return Estado(nuevoBoard, pos + 1)
    }
    
    return Estado(nuevoBoard, pos)
}

// Función auxiliar para validar movimientos
fun esValido(board: CharArray, position: Int, num: Char): Boolean {
    val row = position / 9
    val col = position % 9
    
    // Verificar fila
    for (c in 0 until 9) {
        if (board[row * 9 + c] == num) {
            return false
        }
    }
    
    // Verificar columna
    for (r in 0 until 9) {
        if (board[r * 9 + col] == num) {
            return false
        }
    }
    
    // Verificar subcuadrícula 3x3
    val startRow = (row / 3) * 3
    val startCol = (col / 3) * 3
    
    for (r in 0 until 3) {
        for (c in 0 until 3) {
            if (board[(startRow + r) * 9 + (startCol + c)] == num) {
                return false
            }
        }
    }
    
    return true
}