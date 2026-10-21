public abstract class Plant implements LiquidRequirement{            //Plant är abstract class och implemented
                                                                    // LiquidRequirement Interface

    private  String name ;               //Encapsulation
    private  double hight;              //Encapsulation
    protected LiquidType type;

    public Plant(String name, double hight) {
        this.name = name;
        this.hight = hight;
    }


    //Encapsulation to use getter method for access privat field som name,height
    public String getName() {
        return name;
    }

    public double getHight() {
        return hight;
    }



    public abstract double calculateAmount();           //Abstract method from LiquidRequirement Interface

    @Override
    public String toString() {
        return "Plant{" +
                "name='" + name + '\'' +
                ", hight=" + hight +
                ", type=" + type +
                '}';
    }
    @Override
    public LiquidType getLiquidType(){
        return type;
    }


}
