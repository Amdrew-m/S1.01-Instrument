package nivel1.ejercicio1;

public abstract class Instrument {

    private String name;
    private double price;

    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
    }

    public double getPrice() { return price;}

    public  String getName(){ return name;}

    public abstract void play();

    static {
        System.out.println("Inicializando");
    }







}
