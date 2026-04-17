package punto1;

public class Mostrar {


	    public static void main(String[] args) {
	        Persona persona1 = new Persona();

	        persona1.setNombre("Julian");
	        persona1.setEdad(18);
	        persona1.setGmail("julian@gmail.com");

	        System.out.println("nombre: " + persona1.getNombre() );
	        System.out.println("edad: " + persona1.getEdad() );
	        System.out.println("¿es mayor? " + persona1.sosMayor());
	        System.out.println("gmail: " + persona1.getGmail() );
	        char letra = 'l';
	        System.out.println("la letra" + letra + " aparece " + persona1.repeticionesDeLetra(letra) );
	        
	    }
	}
	


