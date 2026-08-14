package com.alejo.upbtec.semana1.com.upb.tec.seman2

data class Producto(
    val nombre: String,
    val categoria: String,
    val precio: Int,
    val stock: Int
)

fun productosDisponibles(productos: List<Producto>): List<Producto> =
    productos.filter { it.stock > 0 }

fun productosCostosos(productos: List<Producto>): List<Producto> =
    productos.filter { it.precio > 100_000 }

fun buscarProductos(
    productos: List<Producto>,
    criterio: (Producto) -> Boolean
): List<Producto> = productos.filter(criterio)

fun imprimirProductos(titulo: String, productos: List<Producto>) {
    println("== $titulo (${productos.size}) ==")
    if (productos.isEmpty()) {
        println("  (sin resultados)")
        return
    }
    productos.forEach {
        println(
            "  - ${it.nombre.padEnd(20)} | ${it.categoria.padEnd(12)} | " + "precio: ${it.precio} | stock: ${it.stock}")
    }
}

fun main() {
    val productos = listOf(
        Producto("Mouse", "Componentes", 70000, 50),
        Producto("Cable USB", "Cables", 15000, 8),
        Producto("Airpods", "Apple", 80000, 85),
        Producto("Pantalla", "Componentes", 389000, 9)
    )

    imprimirProductos("Productos disponibles", productosDisponibles(productos))

    imprimirProductos("Productos costosos", productosCostosos(productos))

    imprimirProductos(
        "Búsqueda dinámica: stock mayor a 10 (varias categorías)",
        buscarProductos(productos) { it.stock > 10 }
    )

    imprimirProductos(
        "Búsqueda dinámica: precio < 100.000 y con stock",
        buscarProductos(productos) { it.precio < 100_000 && it.stock > 0 }
    )

}