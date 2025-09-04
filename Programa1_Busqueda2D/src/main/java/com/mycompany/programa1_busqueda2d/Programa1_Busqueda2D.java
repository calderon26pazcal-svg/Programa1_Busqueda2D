/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;

/**
 *
 * @author USUARIO}
 */
public class Programa1_Busqueda2D {

    public static void main(String[] args) {
        int B [][] = {{10,50,35},
                      {12,25,36},
                      {53,48,15}};
        int filas = B.length;
        int columnas = B[0].length;
        
        int i,j, c = -1, f = -1;
        
        int dato = 36;
        
        for(i=0;i<filas;i++){
            for(j=0;j<columnas;j++){
                if(dato == B[i][j]){
                    f = j;
                    c = j;
                    break;
                }
            }
            if(c != -1){
            break;
            }
                
                }
        if (c == -1 && f == -1){
            System.out.println("El dato no esta en la matriz ");
        }else{
            System.out.println("El dato se encuentra en la fila "+f+" y en la columna "+c+"");
        }
    }
}
