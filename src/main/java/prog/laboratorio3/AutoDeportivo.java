/*



 */
package prog.laboratorio3;

/**
 *
 * @author diego
 */
public class AutoDeportivo extends Auto{
    //atributos propios
    private double velocidadmaxima;
    private double aceleracion0a100 ;
    
    public AutoDeportivo(String marca , String modelo , String color ,
                        double precio , Motor motor, double velocidadmaxima ,double aceleracion ){
        super(marca , modelo, color , motor , precio);
        this.velocidadmaxima = velocidadmaxima;
        aceleracion0a100 = aceleracion;
        this.motor.setFrecuenciacambioaceite(30000);//se modifica la frecuencia de cambio de aceite        
    }
    //metodos propios
    public double getVelocidadmaxima() {
        return velocidadmaxima;
    }

    public void setVelocidadmaxima(double velocidadmaxima) {
        this.velocidadmaxima = velocidadmaxima;
    }

    public double getAceleracion0a100() {
        return aceleracion0a100;
    }

    public void setAceleracion0a100(double aceleracion0a100) {
        this.aceleracion0a100 = aceleracion0a100;
    }
    
    
    @Override
      public String toString() {
       return "\n-----------AUTO DEPORTIVO-------------"+
              "\nMarca : " + getMarca() + "\n" + "Modelo : "+ getModelo()+
              "\nVelocidad Maxima(km/h) : " + getVelocidadmaxima() + "\n" + "Aceleracion de 0 a 100(seg):"+ getAceleracion0a100()+
               "\nColor : " + getColor() + "\n Precio: USD "+ getPrecio()+
               "\n  Kilometros recorridos : " + motor.getKilometrosRecorridos() +
               "\n  Motor(Cilindrada) : " + motor.getCilindrada()+"L" +
               "\n  Motor(Caballos de fuerza) : " + motor.getCaballosFuerza()+"HP"+
               "\n------------------------------------------------------";  
    }
}
