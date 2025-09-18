package com.example.agenda_de_contactos

class cls_Agenda {
    private val contactos = mutableListOf<cls_Contacto>()

    fun agregarContacto(nombre: String, numero: String) {
        val contacto = cls_Contacto(nombre, numero)
        contactos.add(contacto)
        println("Contacto agregado")
    }

    fun mostrarContacto() {
        if (contactos.isEmpty()) {
            println("No hay contactos que mostrar")
        }
        else
        {
            println("Contactos:")
            contactos.forEachIndexed { index, contacto ->
                println("${index + 1}). Nombre: ${contacto.nombre}, Número: ${contacto.numero}")
            }
        }
    }

}