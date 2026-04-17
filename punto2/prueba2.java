package punto2;

public class prueba2 {
    public static void main(String[] args) {
    CuentaBancaria banco= new CuentaBancaria();
    banco.setTitular("julian");
  
    
    System.out.println(banco);
    
    	
    System.out.println("depositar: ");
    banco.depositar(1000);
    System.out.println(banco);
	
    System.out.println("extraccion y saldo final: : ");
    banco.extraer(700);
    System.out.println(banco);
   
    	
    }

}
