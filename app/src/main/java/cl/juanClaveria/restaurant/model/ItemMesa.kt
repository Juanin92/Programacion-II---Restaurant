package cl.juanClaveria.restaurant.model

class ItemMesa {
    var cantidad: Int
    val itemMenu: ItemMenu

    constructor(itemMenu: ItemMenu, cant: Int){
        this.itemMenu = itemMenu
        this.cantidad = cant
    }

    fun calcularSubtotal(): Int{
        val precio = itemMenu.precio.toIntOrNull() ?: 0
        return precio * cantidad
    }
}