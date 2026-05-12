/*




 */
package prog.laboratorio3;

/**
 *
 * @author diego
 */
public class AutoUtilitario extends Auto{
    //atributos propios
    private double volumendecarga;
    private double capacidadecarga;

    public AutoUtilitario(String marca , String modelo , String color ,
                        double precio , Motor motor, double volumendecarga ,double capacidaddecarga ){
        super(marca , modelo, color , motor , precio); 
        this.volumendecarga = volumendecarga;
        this.capacidadecarga = capacidaddecarga;
    }
    
   //metodos propios
    public double getVolumendecarga() {
        return volumendecarga;
    }
    
    public void setVolumendecarga(double volumendecarga) {
        this.volumendecarga = volumendecarga;
    }

    public double getCapacidadecarga() {
        return capacidadecarga;
    }

    public void setCapacidadecarga(double capacidadecarga) {
        this.capacidadecarga = capacidadecarga;
    }
    @Override
      public String toString() {
       return "\n-----------AUTO UTILITARIO-------------"+
              "\nMarca : " + getMarca() + "\n" + "Modelo : "+ getModelo()+
              "\nVolumen de Carga(metros 3) : " + getVolumendecarga() + "\n" + "Capacidad de carga(kilogramos) : "+ getCapacidadecarga()+
               "\nColor : " + getColor() + "\n Precio: USD "+ getPrecio()+
               "\n  Kilometros recorridos : " + motor.getKilometrosRecorridos() +
               "\n  Motor(Cilindrada) : " + motor.getCilindrada()+"L" +
               "\n  Motor(Caballos de fuerza) : " + motor.getCaballosFuerza()+"HP"+
               "\n------------------------------------------------------";  
    }
}
