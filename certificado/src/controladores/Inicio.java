package controladores;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.imageio.ImageIO;

/**
 * Clase Inicio: Generación de certificados.
 * Aplicación que trabaja con gráficos 2D para añadir información en ficheros binarios.
 * * @author IOG
 * @version 1.0 (esperemos que no más)
 */


public class Inicio {

    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);

        try {
            // Consolita inicial de toma de datos
            System.out.println("--- GENERADOR DE CERTIFICADOS ---");
            System.out.println("       --- BIENVENIDO ---        ");
            System.out.print("Introduzca nombre y apellidos del alumno: ");
            String nombreAlumno = sc.nextLine();

            System.out.print("Introduzca el ciclo ");
            String estudios = sc.nextLine();
            
            // Nombre del ciclo
            System.out.print("Nombre del Ciclo ");
            String nombreDelCiclo = sc.nextLine();

            System.out.print("Introduzca el período académico : ");
            String periodo = sc.nextLine();

            // Poner iniciales en el archivo
          
            StringBuilder iniciales = new StringBuilder();
            for (String parte : nombreAlumno.split(" ")) {
                if (!parte.isBlank()) {
                    iniciales.append(parte.toUpperCase().charAt(0));
                }
            }

            // Leer el fichero
            File imagenBase = new File("certificado.jpg");
            if (!imagenBase.exists()) {
                System.err.println("Error crítico: Fichero base 'certificado.jpg' no encontrado en el root.");
                return;
            }
            
            // Para manipular la imagen
            BufferedImage imagen = null;
			try {
				imagen = ImageIO.read(imagenBase);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            
            // Contexto gráfico 
            Graphics2D g2d = imagen.createGraphics();

         
            // Anti-aliasing (buscar pq no entiendo ni papa)
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            
            // 
            
            // EDITAR EL DIBUJO 
            
         //  Nombre del Alumno
            g2d.setFont(new Font("Times New Roman", Font.BOLD, 50));
            g2d.setColor(Color.WHITE); 
            escribirCentrado(g2d, nombreAlumno, imagen.getWidth(), imagen.getHeight() / 3 + 50);
          
            g2d.drawString(nombreAlumno, 400, 440);

            //  Ciclo 
            g2d.setFont(new Font("Arial", Font.ITALIC, 30));
            g2d.setColor(Color.BLACK); 
            g2d.drawString(estudios, 402,443);
            
          
            
            // Nombre del ciclo
           
            g2d.setFont(new Font("Arial", Font.BOLD, 25));
            g2d.drawString(nombreDelCiclo, 560,443);

            //  Período Académico 
            g2d.setFont(new Font("Arial", Font.PLAIN, 25));
            g2d.setColor(Color.BLACK); 
            g2d.drawString(periodo, 660,489);

         
            g2d.dispose();

           
            // Localizamos  el escritorio del usuario actual
            String rutaEscritorio = System.getProperty("user.home") + File.separator + "Desktop" + File.separator;
            File archivoSalida = new File(rutaEscritorio + "CertificadoCompleto" + iniciales + ".jpg");
            
            // Escribimos el flujo de datos binarios al disco
            try {
				ImageIO.write(imagen, "jpg", archivoSalida);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

            System.out.println("\n¡Operación exitosa!");
            System.out.println("Archivo generado: " + archivoSalida.getAbsolutePath());

        }
            	finally {
            
            
           
            sc.close();
        }
    }

//POSICION DE DATOS
    private static void escribirCentrado(Graphics2D g2d, String texto, int anchoImagen, int y) {
        
        FontMetrics fm = g2d.getFontMetrics();
 
        int x = (anchoImagen - fm.stringWidth(texto)) / 2;
        g2d.drawString(texto, x, y);
    }
}