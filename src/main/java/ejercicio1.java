
import java.util.Scanner;


public class ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		String leer;
		int nota, notas = 0, numAsignaturas = 0;
		float media = 0;
		
		while(numAsignaturas <= 0) {
			System.out.print("Introduce el número de asignaturas: ");
			leer = scan.nextLine();
			numAsignaturas = Integer.parseInt(leer);
			if(numAsignaturas <= 0) {
				System.out.println("Error: el número de asignaturas debe ser mayor que 0");
				
			}
		}
		
		
		for(int i = 0; i<numAsignaturas; i++) {
			
			do {
				System.out.print("Introduce la nota de la asignatura "+(i+1)+" (0 - 10):");
				leer = scan.nextLine();
				nota = Integer.parseInt(leer);
				if(nota < 0) {
					System.out.println("Error:La nota debe estar entre 0 y 10");
				}
				if(nota > 10) {
					System.out.println("Error: La nota debe estar entre 0 y 10");
				}
			}while(nota < 0 || nota>10);
				
			notas = nota + notas;
			nota = 0;
		}
		
		media = notas / numAsignaturas;
		System.out.println("La media del alumno es: "+media);
		System.out.print("Valoración: ");
		
		if(media<5) {
			System.out.print("Suspenso");
		}else if (media <7) {
			System.out.print("Aprobado");
		}else if (media < 9) {
			System.out.print("Notable");
		}else {
			System.out.println("Sobresaliente");
		}
		
		
	}

}
