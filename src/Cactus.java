public class Cactus extends Plant{                              //arv

    private static final double FIXAMOUNT =0.02;

    Cactus(String name, double height){
        super(name,height);          //Inherit from plant class
        this.type =LiquidType.PROTEIN_DRINK;
    }



    @Override
    public double calculateAmount() {                   //POLYMORFISM
        return FIXAMOUNT;
    }



}
