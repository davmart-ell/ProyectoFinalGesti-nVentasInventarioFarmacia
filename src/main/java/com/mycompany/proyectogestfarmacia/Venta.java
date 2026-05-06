package com.mycompany.proyectogestfarmacia;

public class Venta {
    public void vender(){
        System.out.println("Venta realizada");
    }

    public void vender(String producto){
        System.out.println("Venta del producto: " + producto);
    }

    public void vender(String producto, int cantidad){
        System.out.println("Venta de " + cantidad + " unidades de " + producto);
    }
}
