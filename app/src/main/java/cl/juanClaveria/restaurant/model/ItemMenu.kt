package cl.juanClaveria.restaurant.model

class ItemMenu {
    val nombre: String
    val precio: String

    constructor(nombre: String, precio: String){
        this.nombre = nombre
        this.precio = precio
    }
}