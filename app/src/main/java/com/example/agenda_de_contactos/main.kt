package com.example.agenda_de_contactos
fun main() {

    val agenda = cls_Agenda()
    var op: Int

    do {
        println("\n1) Agregar  2) Mostrar  0) Salir")
        op = readLine()?.toIntOrNull() ?: 0

        when (op) {
            1 -> {
                print("Nombre: ");
                val nombre = readLine() ?: ""
                print("Número: ");
                val numero = readLine() ?: ""
                agenda.agregarContacto(nombre, numero)
            }

            2 -> agenda.mostrarContacto()
            0 -> println("Saliendo...")
            else -> println("Opción inválida")
        }
    } while (op != 0)
}
