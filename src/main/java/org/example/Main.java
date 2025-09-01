package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        System.out.println("sistema de control de acesor de personas");
        // Recibir el peso sumado de 5 usuario ( pesoUsuario)
        // recibir la altura sumada de los 5 usuarios (alturausuario)

        Scanner LeerTeclado= new Scanner(System.in);

        Integer pesoUsuario;
        Integer alturaUsuario;

        System.out.println(" digita el peso de los 5 usuarios");
        pesoUsuario=LeerTeclado.nextInt();

        System.out.println("digita el peso de los 5 usuarios");
        alturaUsuario=LeerTeclado.nextInt();

        if (pesoUsuario<150){
            System.out.println("pasa");
        }else {
            System.out.println("no pasa");
        }

    }
}