package com.clases;

public class ComputadorPortatil extends ProductosElectrodomesticos {

    private String marca;
    private int memoriaRam;
    private int numeroSerie;

    public ComputadorPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRam,
            int numeroSerie) {
        super(nombre, precio, cantidadDisponible);

        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroSerie = numeroSerie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + getNombre() + "\n" +
                "Precio: " + getPrecio() + "\n" +
                "Cantidad Disponible: " + getCantidadDisponible() + "\n" +
                "Marca: " + marca + "\n" +
                "Memoria RAM: " + memoriaRam + "\n" +
                "Numero de Serie: " + numeroSerie + "\n");
    }
}
