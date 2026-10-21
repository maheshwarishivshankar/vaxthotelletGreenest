public class CarnivorousPlant extends Plant{                //CarnivorousPlant inherits from Plant



    private static final double BASEAMOUNT = 0.1;
    private static final double LITERPERMETER = 0.2;

    CarnivorousPlant(String name,double height){
        super(name,height);        //Same inherit from plant class
        this.type =LiquidType.MINERAL_WATER;
    }


    @Override
    public double calculateAmount(){                            //POLYMORFISM
        return  BASEAMOUNT +( LITERPERMETER* getHight() );
    }




}
