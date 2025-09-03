package com.clases;

public class Televisor extends ProductosElectrodomesticos {

    private int tamanoPantalla;
    private int resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanoPantalla, int resolucion) {

        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    public int getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(int tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public int getResolucion() {
        return resolucion;
    }

    public void setResolucion(int resolucion) {
        this.resolucion = resolucion;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + getNombre() + "\n" +
                "Precio: " + getPrecio() + "\n" +
                "Cantidad Disponible: " + getCantidadDisponible() + "\n" +
                "Tamaño de pantalla: " + tamanoPantalla + "\n" +
                "Resolucion: " + resolucion + "\n");
    }
}
