package punto2;

public class CuentaBancaria {
	private String titular; 
	private double saldo;


	private int cantidadDepositos;
	private int cantidadDextracciones;
	
	public void setTitular (String titular) {
		this.titular = titular;
	}
	
	
    public String getTitular() {
		return titular;
	}


	public double getSaldo() {
		return saldo;
	}

    public int getCantidadDepositos() {
		return cantidadDepositos;
	}


	public int getCantidadDextracciones() {
		return cantidadDextracciones;
	}


	public void depositar (double cantidad) {
    saldo += cantidad;	
    cantidadDepositos +=1;
    	
    }
    public boolean extraer(double cantidad) {
        boolean respuesta;
        saldo-=cantidad;
        cantidadDextracciones++;

        if (cantidad <= saldo) {
            respuesta = true;
        } else {
            respuesta = false;
        }

        return respuesta;
    }


	@Override
	public String toString() {
		return "CuentaBancaria [titular=" + titular + ", saldo=" + saldo + ", cantidadDepositos=" + cantidadDepositos
				+ ", cantidadDextracciones=" + cantidadDextracciones + "]";
	}


	

   


}
