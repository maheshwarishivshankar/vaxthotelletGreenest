public class Palm extends Plant{                        //Palm inherits from Plant

    private static final double LITERPERMETER = 0.5;

    public Palm(String name, double height) {
        super(name, height);    //Inherit from parent class plant
        this.type=LiquidType.TAP_WATER;
    }


   @Override
    public  double calculateAmount(){                       //POLYMORFISM
        return LITERPERMETER * getHight();

    }




}
