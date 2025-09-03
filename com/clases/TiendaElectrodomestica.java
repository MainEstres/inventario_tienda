package com.clases;

import java.util.ArrayList;

public class TiendaElectrodomestica {

    public static ArrayList<ProductosElectrodomesticos> listaDeProductos = new ArrayList<>();

    public void agregarProducto(ProductosElectrodomesticos producto) {
        listaDeProductos.add(producto);
    }

    public void mostrarTodosProductos() {
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay productos en el inventario");
        } else {
            for (ProductosElectrodomesticos producto : listaDeProductos) {
                producto.mostrarInformacion();
            }
        }
    }

    public void buscarProducto(String nombre) {
        boolean existe = false;

        for (ProductosElectrodomesticos producto : listaDeProductos) {
            if (producto.getNombre().equals(nombre)) {
                existe = true;
                break;
            }
        }

        if (existe) {
            System.out.println("Hay existencias del productos");
        } else {
            System.out.println("No queda stock");
        }
    }

    public void realizarCompra(ProductosElectrodomesticos producto,int cantidad){
        if(producto.getCantidadDisponible() == 0){
            System.out.println("Producto agotado");
        }else if(cantidad > producto.getCantidadDisponible()){
            System.out.println("No hay suficiente stock disponible. Stock actual: " + producto.getCantidadDisponible());
        }else {
            producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidad);
            System.out.println("Venta realizada: " + cantidad + " unidad(es). Stock restante: " + producto.getCantidadDisponible());
        }
    }
}
