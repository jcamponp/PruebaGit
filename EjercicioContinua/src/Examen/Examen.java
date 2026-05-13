package Examen;

import java.io.File;
import java.io.IOException;

public class Examen {
	public static void main(String[] args) throws IOException {
		// Ruta absoluta
		String rutaBase = "C:\\";
		String nombreCarpeta = "CarpetaPrueba";
		String nombreFichero = "Prueba.txt";

		File carpeta = new File(rutaBase + nombreCarpeta);
		File fichero = new File(carpeta.getAbsolutePath() + "\\" + nombreFichero);

		// 1º Crear Carpeta
		if(carpeta.exists()) {
			System.out.println("La carpeta ya existe");
		}else {
			boolean creada = carpeta.mkdir();
			if(creada) {
				System.out.println("Has creado la carpeta correctamente");
			}else {
				System.out.println("No se ha podido crear la carpeta");
			}
		}
		//2º Crear el archivo .txt
		
		if(fichero.exists()) {
			System.out.println("El fichero ya existe");
		}else {
			boolean creado = fichero.createNewFile();
			if(creado) {
				System.out.println("Se ha creado correctamente el fichero");
			}else {
				System.out.println("No se pudo crear correctamente el fichero");
			}
		}
		
		//3ºBorrar fichero
		if(fichero.exists()) {
			boolean borrado = fichero.delete();
			if(borrado) {
				System.out.println("El fichero ha sido borrado correctamente");
			}else {
				System.out.println("No se pudo borrar correctamente");
			}
		}else {
			System.out.println("El fichero no existe");
		}
		
		//4ºBorrar fichero
				if(carpeta.exists()) {
					boolean borrado = carpeta.delete();
					if(borrado) {
						System.out.println("La carpeta ha sido borrada correctamente");
					}else {
						System.out.println("No se pudo borrar correctamente");
					}
				}else {
					System.out.println("La carpeta no existe");
				}
	}
	
	

}
