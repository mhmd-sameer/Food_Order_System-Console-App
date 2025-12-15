public class Order{
    int Id;
    String Name;
    int Quantity;

    public Order(int Id,String Name, int Quantity)
    {
        this.Id = Id;
        this.Name = Name;
        this.Quantity = Quantity;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name)
    {
        this.Name = Name;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }

}