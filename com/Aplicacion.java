package com;

import com.clases.ComputadorPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectrodomestica;

public class Aplicacion {
    public static void main(String[] args) {
        Televisor t1 = new Televisor("Lg", 15000, 10, 32, 1080);
        ComputadorPortatil c1 = new ComputadorPortatil("Lenovo Legion 5 pro", 1000000, 10, "Lenovo", 16, 1574621421);
        Televisor t2 = new Televisor( "Caixun", 120000, 8, 42, 1080);
        ComputadorPortatil c2 = new ComputadorPortatil("Acer Nitro 5", 500000, 12, "Acer", 16, 544123874);


        TiendaElectrodomestica tienda = new TiendaElectrodomestica();
        tienda.agregarProducto(t1);
        tienda.agregarProducto(t2);
        tienda.agregarProducto(c1);
        tienda.agregarProducto(c2);

        tienda.realizarCompra(t1, 4);
        tienda.realizarCompra(c2, 5);
        tienda.realizarCompra(c1, 2);
        tienda.realizarCompra(t2, 6);
        System.out.println("---------------------------");
        tienda.mostrarTodosProductos();
        System.out.println("---------------------------");

    }
}
