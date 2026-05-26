package com.uucee;

public class Ejemplo {

    // 1. Variables y Bloques Estáticos (Se ejecutan una sola vez al cargar la clase)
    public static int variableEstatica = inicializarEstatica();

    static {
        System.out.println("--> Bloque estatico ejecutando");
    }

    // 2. Variables y Bloques de Instancia (Se ejecutan CADA VEZ que creas un objeto con 'new')
    public int variableInstancia = inicializarInstancia(); // Nombre corregido aquí

    {
        System.out.println(">> Bloque de instancia ejecutando");
    }

    // 3. Constructor
    public Ejemplo(){
        System.out.println("Constructor ejecutado");
    }

    // 4. Métodos de inicialización (Se les agregó el 'return')
    public static int inicializarEstatica(){
        System.out.println("Variable estatica inicializada");
        return 10; // Corregido: Ahora sí devuelve un int
    }

    public int inicializarInstancia(){
        System.out.println("Variable de instancia inicializada");
        return 20; // Corregido: Ahora sí devuelve un int
    }
}