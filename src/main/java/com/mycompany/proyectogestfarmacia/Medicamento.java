package com.mycompany.proyectogestfarmacia;

public class Medicamento extends Producto {
    
    private String fechaVencimiento;

    public Medicamento(int id, String nombre, double precio, int stock, String fechaVencimiento) {
        super(id, nombre, precio, stock);
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public void mostrarProducto(){
        System.out.println("Medicamento: " + getNombre() + " | Vence: " + fechaVencimiento);
    }
    
}
