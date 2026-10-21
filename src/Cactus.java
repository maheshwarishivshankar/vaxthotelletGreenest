public class Cactus extends Plant{                              //Cactus inherits from Plant


    private static final double FIXAMOUNT =0.02;

    Cactus(String name, double height){
        super(name,height);          //Inherit from parent class plant
        this.type =LiquidType.PROTEIN_DRINK;
    }



    @Override
    public double calculateAmount() {                   //POLYMORFISM
        return FIXAMOUNT;
    }



}
