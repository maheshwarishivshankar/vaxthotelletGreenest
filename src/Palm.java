public class Palm extends Plant{                        //arv

    private static final double LITERPERMETER = 0.5;

    public Palm(String name, double height) {
        super(name, height); // arv
        this.type=LiquidType.TAP_WATER;
    }


   @Override
    public  double calculateAmount(){                       //POLYMORFISM
        return LITERPERMETER * getHight();

    }




}
