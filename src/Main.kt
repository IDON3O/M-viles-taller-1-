fun main() {
    // TALLER 1

    // ejercicio1()
    // ejercicio2()
    // ejercicio3()
    // ejercicio4()
    // ejercicio5()
    // ejercicio6()
    // ejercicio7()
    // ejercicio8()
    // ejercicio9()
    // ejercicio10()
    // ejercicio11()
    // ejercicio12()
    // ejercicio13()
    // ejercicio14()
    // ejercicio15()
    // ejercicio16()
    // ejercicio17()
    // ejercicio18()
    // ejercicio19()
    // ejercicio20()
}

fun imprimirMatriz(matriz: Array<IntArray>) {
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }
}

fun leerMatriz(filas: Int, columnas: Int): Array<IntArray> {
    val matriz = Array(filas) { IntArray(columnas) }
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }
    return matriz
}

// EJERCICIOS

// Ejercicio 1
fun ejercicio1() {
    print("Ingrese número de filas: ")
    val filas = readLine()!!.toInt()
    print("Ingrese número de columnas: ")
    val columnas = readLine()!!.toInt()

    val matriz = leerMatriz(filas, columnas)
    print("Digite el número para multiplicar la matriz: ")
    val k = readLine()!!.toInt()

    val resultado = Array(filas) { IntArray(columnas) }
    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            resultado[i][j] = matriz[i][j] * k
        }
    }

    println("Matriz resultante:")
    imprimirMatriz(resultado)
}

// Ejercicio 2
fun ejercicio2() {
    print("Ingrese el orden P de la matriz cuadrada: ")
    val p = readLine()!!.toInt()
    val matriz = leerMatriz(p, p)

    val diagPrin = Array(p) { IntArray(p) }
    val diagSec = Array(p) { IntArray(p) }
    val triSup = Array(p) { IntArray(p) }
    val triInf = Array(p) { IntArray(p) }

    for (i in 0 until p) {
        for (j in 0 until p) {
            if (i == j) diagPrin[i][j] = matriz[i][j]
            if (i + j == p - 1) diagSec[i][j] = matriz[i][j]
            if (i <= j) triSup[i][j] = matriz[i][j]
            if (i >= j) triInf[i][j] = matriz[i][j]
        }
    }

    println("Diagonal principal:"); imprimirMatriz(diagPrin)
    println("Diagonal secundaria:"); imprimirMatriz(diagSec)
    println("Triangular superior:"); imprimirMatriz(triSup)
    println("Triangular inferior:"); imprimirMatriz(triInf)
}

// Ejercicio 3
fun ejercicio3() {
    print("Ingrese número de filas: ")
    val filas = readLine()!!.toInt()
    print("Ingrese número de columnas: ")
    val columnas = readLine()!!.toInt()

    val matriz = leerMatriz(filas, columnas)
    val transpuesta = Array(columnas) { IntArray(filas) }

    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            transpuesta[j][i] = matriz[i][j]
        }
    }

    println("Matriz original:"); imprimirMatriz(matriz)
    println("Transpuesta:"); imprimirMatriz(transpuesta)
}

// Ejercicio 4
fun ejercicio4() {
    var filas: Int
    var columnas: Int
    do {
        print("Ingrese número de filas (>0): ")
        filas = readLine()!!.toInt()
        print("Ingrese número de columnas (>0): ")
        columnas = readLine()!!.toInt()
    } while (filas <= 0 || columnas <= 0)

    val matriz = leerMatriz(filas, columnas)

    println("¿Es cuadrada? ${if (filas == columnas) "Sí" else "No"}")

    var sumaTotal = 0
    for (i in 0 until filas) {
        for (j in 0 until columnas) sumaTotal += matriz[i][j]
    }
    println("Promedio total = ${sumaTotal.toDouble() / (filas * columnas)}")

    println("Promedio por fila:")
    for (i in 0 until filas) {
        val sumaFila = matriz[i].sum()
        println("Fila $i = ${sumaFila.toDouble() / columnas}")
    }

    println("Promedio por columna:")
    for (j in 0 until columnas) {
        var sumaCol = 0
        for (i in 0 until filas) sumaCol += matriz[i][j]
        println("Columna $j = ${sumaCol.toDouble() / filas}")
    }
}

// Ejercicio 5
fun ejercicio5() {
    print("Ingrese número de filas: ")
    val filas = readLine()!!.toInt()
    print("Ingrese número de columnas: ")
    val columnas = readLine()!!.toInt()

    val matriz = leerMatriz(filas, columnas)

    var esRala = true
    for (i in 0 until filas) {
        var unosFila = 0
        for (j in 0 until columnas) {
            if (matriz[i][j] == 1) unosFila++
            else if (matriz[i][j] != 0) esRala = false
        }
        if (unosFila != 1) esRala = false
    }

    for (j in 0 until columnas) {
        var unosCol = 0
        for (i in 0 until filas) {
            if (matriz[i][j] == 1) unosCol++
        }
        if (unosCol != 1) esRala = false
    }

    println("¿La matriz es rala? ${if (esRala) "Sí" else "No"}")
}

// Ejercicio 6
fun ejercicio6() {
    print("Ingrese filas: "); val n = readLine()!!.toInt()
    print("Ingrese columnas: "); val m = readLine()!!.toInt()
    println("Matriz A:"); val A = leerMatriz(n, m)
    println("Matriz B:"); val B = leerMatriz(n, m)

    val suma = Array(n) { IntArray(m) }
    val multiplicacion = Array(n) { IntArray(m) }

    for (i in 0 until n) {
        for (j in 0 until m) {
            suma[i][j] = A[i][j] + B[i][j]
            multiplicacion[i][j] = A[i][j] * B[i][j]
        }
    }

    println("Suma:"); imprimirMatriz(suma)
    println("Multiplicación (elemento a elemento):"); imprimirMatriz(multiplicacion)
}

// Ejercicio 7
fun ejercicio7() {
    print("Ingrese filas: "); val n = readLine()!!.toInt()
    print("Ingrese columnas: "); val m = readLine()!!.toInt()
    val matriz = leerMatriz(n, m)

    println("Matriz original:"); imprimirMatriz(matriz)

    // a) Eliminar fila x
    print("Ingrese fila a eliminar: ")
    val x = readLine()!!.toInt()
    if (x in 0 until n) {
        val sinFila = matriz.filterIndexed { i, _ -> i != x }.toTypedArray()
        println("Matriz sin fila $x:"); imprimirMatriz(sinFila)
    }

    // b) Eliminar columna y
    print("Ingrese columna a eliminar: ")
    val y = readLine()!!.toInt()
    if (y in 0 until m) {
        val sinColumna = Array(n) { i -> matriz[i].filterIndexed { j, _ -> j != y }.toIntArray() }
        println("Matriz sin columna $y:"); imprimirMatriz(sinColumna)
    }

    // c) Insertar fila en x
    print("Ingrese posición para nueva fila: ")
    val posFila = readLine()!!.toInt()
    if (posFila in 0..n) {
        val nuevaFila = IntArray(m) { 0 }
        val conFila = matriz.toMutableList()
        conFila.add(posFila, nuevaFila)
        println("Matriz con nueva fila en $posFila:"); imprimirMatriz(conFila.toTypedArray())
    }

    // d) Insertar columna en y
    print("Ingrese posición para nueva columna: ")
    val posCol = readLine()!!.toInt()
    if (posCol in 0..m) {
        val conColumna = Array(matriz.size) { i ->
            val fila = matriz[i].toMutableList()
            fila.add(posCol, 0)
            fila.toIntArray()
        }
        println("Matriz con nueva columna en $posCol:"); imprimirMatriz(conColumna)
    }
}

// Ejercicio 8
fun ejercicio8() {
    print("Ingrese el orden de la matriz cuadrada: ")
    val n = readLine()!!.toInt()
    val matriz = leerMatriz(n, n)

    println("Matriz original:"); imprimirMatriz(matriz)

    for (i in 0 until n) {
        for (j in 0 until n) {
            matriz[i][j] = if (matriz[i][j] < 0) 0 else 9
        }
    }

    println("Matriz cambiada:"); imprimirMatriz(matriz)
}

// Ejercicio 9
fun ejercicio9() {
    print("Ingrese número de sucursales: ")
    val n = readLine()!!.toInt()
    val ventas = leerMatriz(n, 12)

    val totalCompania = ventas.sumOf { it.sum() }
    println("Total ventas compañía = $totalCompania")

    for (i in 0 until n) {
        val totalSucursal = ventas[i].sum()
        println("Sucursal $i total ventas = $totalSucursal")
    }

    val sucursalMax = ventas.map { it.sum() }.withIndex().maxBy { it.value }
    println("Sucursal que más vendió = ${sucursalMax.index} con ${sucursalMax.value}")

    val meses = IntArray(12)
    for (j in 0 until 12) {
        for (i in 0 until n) meses[j] += ventas[i][j]
    }
    val mesMin = meses.withIndex().minBy { it.value }
    println("Mes que menos vendió la compañía = ${mesMin.index + 1} con ${mesMin.value}")
}

// Ejercicio 10
fun ejercicio10() {
    print("Ingrese número de estudiantes: ")
    val m = readLine()!!.toInt()
    val calificaciones = leerMatriz(m, 6)

    // a) Promedio de cada estudiante
    for (i in 0 until m) {
        println("Promedio estudiante $i = ${calificaciones[i].average()}")
    }

    // b y c) Aprobados y reprobados por materia
    for (j in 0 until 6) {
        var aprobados = 0
        var reprobados = 0
        for (i in 0 until m) {
            if (calificaciones[i][j] >= 3) aprobados++ else reprobados++
        }
        println("Materia $j: $aprobados aprobaron, $reprobados reprobaron")
    }

    // d) Promedio por materia
    for (j in 0 until 6) {
        var suma = 0
        for (i in 0 until m) suma += calificaciones[i][j]
        println("Promedio materia $j = ${suma.toDouble() / m}")
    }
}

// Ejercicio 11
fun ejercicio11() {
    print("Ingrese número de empleados: ")
    val n = readLine()!!.toInt()
    val datos = Array(n) { IntArray(3) } // [codigo, horasNormales, horasExtra]

    for (i in 0 until n) {
        print("Código empleado: "); datos[i][0] = readLine()!!.toInt()
        print("Horas normales: "); datos[i][1] = readLine()!!.toInt()
        print("Horas extra: "); datos[i][2] = readLine()!!.toInt()
    }

    for (i in 0 until n) {
        val codigo = datos[i][0]
        val horasNormales = datos[i][1]
        val horasExtra = datos[i][2]
        val pagoNormales = horasNormales * 2350
        val pagoExtra = horasExtra * 3500
        val total = pagoNormales + pagoExtra

        println("Empleado $codigo -> Normales: $horasNormales ($pagoNormales), Extra: $horasExtra ($pagoExtra), Total: $total")
    }
}

// Ejercicio 12 al 20: generación de patrones
fun ejercicio12() {
    print("Ingrese un N impar > 3: "); val n = readLine()!!.toInt()
    val matriz = Array(n) { IntArray(n) }
    for (i in 0 until n) for (j in 0 until n) matriz[i][j] = if (i == j) 1 else 0
    imprimirMatriz(matriz)
}

fun ejercicio13() {
    print("Ingrese un N impar > 3: "); val n = readLine()!!.toInt()
    val matriz = Array(n) { IntArray(n) { 4 } }
    for (i in 0 until n) for (j in 0 until n) {
        if (i == n / 2 || j == n / 2) matriz[i][j] = 1
    }
    imprimirMatriz(matriz)
}
