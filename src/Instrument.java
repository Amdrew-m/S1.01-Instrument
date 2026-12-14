public abstract class Instrument {

    private String name;
    private double price;

    {
        System.out.println("Ejecutando bloque de instancia");
    }

    //constructor
    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
        System.out.println("Ejecutando constructor");
    }
        //metodo que pueden heredar las subclases.
    public abstract void play();

    public double getPrice() {
        return price;
    }

    // bloque static se ejecuta una vez xq pertenece a la clase
    static {
        System.out.println("Se inicializa Instrument = Bloque estatico primero");
    }
    // se puede llamar con la clase sin tener que crear objetos
    public static void showMessage(){
        System.out.println("Metodo static de instrument = Mensaje del metodo va despues ");
    }

}
