package datarecords;

public class Extra {
    public final double price;
    public final ExtraType type;

    public Extra(double price, ExtraType type) {
        this.price = price;
        this.type = type;
    }

    public ExtraType getType(){
        return type;
    }
}
