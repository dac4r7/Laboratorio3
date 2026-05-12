/*



 */
package prog.laboratorio3;

/**
 *
 * @author diego
 */
public class AutoFamiliar extends Auto{
    //Atributos propios
    private final int cantidadpuertas ;
    private final int capacidadasientos;
   
    public AutoFamiliar(String marca , String modelo , String color ,
                        double precio , Motor motor, int cantidadpuertas ,int capacidadasientos){
        super(marca , modelo, color , motor , precio); 
        this.cantidadpuertas = cantidadpuertas;
        this.capacidadasientos = capacidadasientos;
    }
    
    //metodos propios
    public int getCantidadpuertas() {
        return cantidadpuertas;
    }
  
    public int getCapacidadAsientos(){
        return capacidadasientos;
    }

    
    @Override
      public String toString() {
       return "\n-----------AUTO FAMILIAR-------------"+
              "\nMarca : " + getMarca() + "\n" + "Modelo : "+ getModelo()+
              "\nNumero de puertas : " + getCantidadpuertas() + "\n" + "Cantidad de asientos : "+ getCapacidadAsientos()+
               "\nColor : " + getColor() + "\n Precio: USD "+ getPrecio()+
               "\n  Kilometros recorridos : " + motor.getKilometrosRecorridos() +
               "\n  Motor(Cilindrada) : " + motor.getCilindrada()+"L" +
               "\n  Motor(Caballos de fuerza) : " + motor.getCaballosFuerza()+"HP"+
               "\n------------------------------------------------------";  
    }
}
