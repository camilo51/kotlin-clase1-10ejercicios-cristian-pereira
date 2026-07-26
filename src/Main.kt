// Muestra el menú principal y ejecuta el ejercicio seleccionado.
fun main() {
    while (true) {
        println("\n===== MENÚ DE EJERCICIOS =====")
        println("1. Saludo Personalizado")
        println("2. Calculadora Básica")
        println("3. Clasificador de Edad")
        println("4. Contador Regresivo")
        println("5. Promedio de 5 Notas")
        println("6. Validador de Datos")
        println("7. Función con Parámetros por Defecto")
        println("8. Tabla de Multiplicar")
        println("9. Conversor de Temperatura")
        println("10. Resumen Final")
        println("0. Salir")
        print("Seleccione una opción: ")

        val opcion = readln().toIntOrNull() ?: -1

        when (opcion) {
            1 -> ejercicio1()
            2 -> ejercicio2()
            3 -> ejercicio3()
            4 -> ejercicio4()
            5 -> ejercicio5()
            6 -> ejercicio6()
            7 -> ejercicio7()
            8 -> ejercicio8()
            9 -> ejercicio9()
            10 -> ejercicio10()
            0 -> {
                println("Hasta luego.")
                break
            }
            else -> println("Opción inválida.")
        }
    }
}

// Ejecuta el ejercicio del saludo personalizado.
fun ejercicio1() {
    println("\nEjercicio 1")
    saludar()
}

// Solicita el nombre y la edad del usuario.
fun saludar() {
    print("Ingrese su nombre: ")
    val nombre = readln()

    print("Ingrese su edad: ")
    val edad = readln().toIntOrNull() ?: 0

    println("Hola $nombre, tienes $edad años.")
}

// Realiza las operaciones básicas entre dos números.
fun ejercicio2() {
    println("\nEjercicio 2")

    print("Ingrese el primer número: ")
    val num1 = readln().toDoubleOrNull() ?: 0.0

    print("Ingrese el segundo número: ")
    val num2 = readln().toDoubleOrNull() ?: 0.0

    println("Suma: ${num1 + num2}")
    println("Resta: ${num1 - num2}")
    println("Multiplicación: ${num1 * num2}")

    if (num2 != 0.0) {
        println("División: ${num1 / num2}")
    } else {
        println("No se puede dividir entre cero.")
    }
}

// Clasifica la edad ingresada por el usuario.
fun ejercicio3() {
    println("\nEjercicio 3")

    print("Ingrese su edad: ")
    val edad = readln().toIntOrNull() ?: 0

    val categoria = when {
        edad <= 12 -> "Niño"
        edad <= 17 -> "Adolescente"
        edad <= 59 -> "Adulto"
        else -> "Adulto Mayor"
    }

    println("Categoría: $categoria")
}

// Realiza una cuenta regresiva usando while.
fun ejercicio4() {
    println("\nEjercicio 4")

    print("Ingrese un número: ")
    var numero = readln().toIntOrNull() ?: 0

    while (numero >= 0) {
        println(numero)
        numero--
    }
}

// Calcula el promedio de cinco notas.
fun ejercicio5() {
    println("\nEjercicio 5")

    var suma = 0.0

    for (i in 1..5) {
        print("Ingrese la nota $i: ")
        val nota = readln().toDoubleOrNull() ?: 0.0
        suma += nota
    }

    val promedio = suma / 5

    println("Promedio: $promedio")
}

// Valida los datos ingresados utilizando Null Safety.
fun ejercicio6() {
    println("\nEjercicio 6")

    print("Ingrese el nombre: ")
    val nombre = readln().ifBlank { "Sin nombre" }

    print("Ingrese la edad: ")
    val edad = readln().toIntOrNull() ?: 0

    print("Ingrese la altura: ")
    val altura = readln().toDoubleOrNull() ?: 0.0

    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Altura: $altura")
}

// Ejecuta ejemplos de una función con parámetros por defecto.
fun ejercicio7() {
    println("\nEjercicio 7")

    imprimirDatosPersonales()
    imprimirDatosPersonales("Camilo")
    imprimirDatosPersonales("Camilo", 22)
    imprimirDatosPersonales("Camilo", 22, "Medellín")
}

// Muestra los datos personales recibidos.
fun imprimirDatosPersonales(
    nombre: String = "Sin nombre",
    edad: Int = 0,
    ciudad: String = "Sin ciudad"
) {
    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Ciudad: $ciudad")
}

// Muestra la tabla de multiplicar de un número.
fun ejercicio8() {
    println("\nEjercicio 8")

    print("Ingrese un número: ")
    val numero = readln().toIntOrNull() ?: 0

    for (i in 1..10) {
        println("$numero x $i = ${numero * i}")
    }
}

// Convierte temperaturas entre Celsius y Fahrenheit.
fun ejercicio9() {
    println("\nEjercicio 9")

    println("1. Celsius a Fahrenheit")
    println("2. Fahrenheit a Celsius")
    print("Seleccione una opción: ")

    val opcion = readln().toIntOrNull() ?: 0

    if (opcion > 2) {
        println("Opción inválida.")
        return
    }

    print("Ingrese la temperatura: ")
    val temperatura = readln().toDoubleOrNull() ?: 0.0

    when (opcion) {
        1 -> {
            val resultado = (temperatura * 9 / 5) + 32
            println("Resultado: $resultado °F")
        }

        2 -> {
            val resultado = (temperatura - 32) * 5 / 9
            println("Resultado: $resultado °C")
        }

        else -> println("Opción inválida.")
    }
}

// Muestra un resumen con la información del usuario.
fun ejercicio10() {
    println("\nEjercicio 10")

    print("Ingrese su nombre: ")
    val nombre = readln()

    print("Ingrese su edad: ")
    val edad = readln().toIntOrNull() ?: 0

    val categoria = when {
        edad <= 12 -> "Niño"
        edad <= 17 -> "Adolescente"
        edad <= 59 -> "Adulto"
        else -> "Adulto Mayor"
    }

    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Categoría: $categoria")
    println("Hola $nombre, es un gusto conocerte.")
}