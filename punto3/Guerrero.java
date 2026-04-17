package punto3;

public class Guerrero {
	private String nombre;
	private double vitalidad;
	private double armadura;
	private double x;
	private double y;
	
	public Guerrero() {
	this.vitalidad=500;
	this.armadura=1000;
		
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getVitalidad() {
		return vitalidad;
	}
	public void setVitalidad(double vitalidad) {
		this.vitalidad = vitalidad;
	}
	public double getArmadura() {
		return armadura;
	}
	public void setArmadura(double armadura) {
		this.armadura = armadura;
	}
	public double getX() {
		return x;
	}
	public void setX(double x) {
		this.x = x;
	}
	public double getY() {
		return y;
	}
	public void setY(double y) {
		this.y = y;
	}


	@Override
	public String toString() {
		return "Guerrero [nombre=" + nombre + ", vitalidad=" + vitalidad + ", armadura=" + armadura + ", x=" + x
				+ ", y=" + y + "]";
	}

	public void mover (double x, double y)
	{
		this.x+=x;
		this.y+=y;
	}
	

	public void recibeDano (double cantidad) {
	armadura=armadura - cantidad;	
	
    if (armadura < 0) {
        vitalidad = vitalidad + armadura; 
        armadura = 0;
    }

    if (vitalidad < 0) {
        vitalidad = 0;
    }
}
	
		
	}

