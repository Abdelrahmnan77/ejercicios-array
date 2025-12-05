package eje6;

import java.util.Random;

public class eje6 {

	

		 public static void main(String[] args) {

		        int[] tabla = cargarTabla(20, 0, 100); 

		        System.out.println("Array original:");
		        mostrarArray(tabla);

		        invertirArray(tabla);

		        System.out.println("Array invertido:");
		        mostrarArray(tabla);
		    }

		    
		    public static int[] cargarTabla(int n, int valorMin, int valorMax) {
		        Random rand = new Random();
		        int[] array = new int[n];

		        for (int i = 0; i < n; i++) {
		            array[i] = rand.nextInt(valorMax - valorMin + 1) + valorMin;
		        }

		        return array;
		    }

		  
		    public static void invertirArray(int[] array) {
		        int i = 0;
		        int j = array.length - 1;

		        while (i < j) {
		            int temp = array[i];    
		            array[i] = array[j];
		            array[j] = temp;

		            i++;
		            j--;
		        }
		    }

		   
		    public static void mostrarArray(int[] array) {
		        for (int n : array) {
		            System.out.print(n + " ");
		        }
		        System.out.println("/n");
		
		
	}

}
