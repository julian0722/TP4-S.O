package punto1;

public class Persona {
    private String nombre;
    private int edad;
    private String gmail;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public boolean sosMayor() {
        boolean respuesta;

        if (this.edad >= 18) {
            respuesta = true;
        } else {
            respuesta = false;
        }

        return respuesta;
    }

    public int repeticionesDeLetra(char letra) {
        int contador = 0;

        for (int i = 0; i < this.nombre.length(); i++) {
            if (this.nombre.charAt(i) == letra) {
                contador++;
            }
        }

        return contador;
    }
}


