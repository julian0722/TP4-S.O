package punto3;

public class prueba1 {

    public static void main(String[] args) {
        Guerrero guerrero1 = new Guerrero();
        guerrero1.setNombre("Julian");

        System.out.println("Antes de moverse:");
        System.out.println(guerrero1);

        guerrero1.mover(10, -50);
        guerrero1.recibeDano(1200);

        System.out.println("Después de moverse y recibir dano:");
        System.out.println(guerrero1);

    }
}