package cl.juanClaveria.restaurant.model

class CuentaMesa {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    constructor(mesa: Int)

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int){
        var encontrado = false
        for (item in _items){
            if (item.itemMenu.nombre == itemMenu.nombre){
                item.cantidad = cantidad
                encontrado = true
            }
        }
        if (!encontrado){
            _items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    fun agregarItem(itemMesa: ItemMesa){
        agregarItem(itemMesa.itemMenu, itemMesa.cantidad)
    }

    fun calcularTotalSinPropina(): Int{
        var total = 0
        for (item in _items){
            total += item.calcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Int{
        if (aceptaPropina){
            return (calcularTotalSinPropina() * 10) / 100
        } else{
            return 0
        }
    }

    fun calcularTotalConPropina(): Int{
        return calcularPropina() + calcularTotalSinPropina()
    }
}