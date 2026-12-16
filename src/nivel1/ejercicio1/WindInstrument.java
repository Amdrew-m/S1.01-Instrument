package nivel1.ejercicio1;

public class WindInstrument extends Instrument {

    public WindInstrument(String name, double price){
        super( name, price);
    }

    @Override
    public void play(){
        System.out.println("Esta sonando " +  getName());
    }



}
