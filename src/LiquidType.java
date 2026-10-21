public enum LiquidType {                                              //Skapade en enum LiqiuidType

    TAP_WATER ("tap water"),
    MINERAL_WATER ("mineral water"),
    PROTEIN_DRINK ("protein drink");


    String value;
   // String get värde
    LiquidType(String value) {
       this.value=value;
    }

    public String getValue() {
        return value;
    }
}
