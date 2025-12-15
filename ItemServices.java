import java.util.*;
public class ItemServices{
    private final List<Item> Menu = new ArrayList<>();

    public List<Item> getMenu()
    {
        return Menu;
    }

    public String addItem(int id,String Name,double Price)
    {
        for(Item item : Menu)
        {
            if(item.getName().equals(Name))
            {
                return "Item already in list";
            }
        }
        Menu.add(new Item(id,Name,Price));
        return "Item added Successfully";
    }

    public String removeItem(String Name)
    {
        for(Item item : Menu)
        {
            if(item.getName().equals(Name))
            {
                Menu.remove(item);
                return "Item removed from the list";
            }
        }
        return "Item not present in the list";
    }

    public boolean findByName(String Name)
    {
        if (Name == null) return false;

        String fName = Name.trim().toLowerCase();  // normalize input

        for (Item item : Menu)
        {
            String itemName = item.getName().trim().toLowerCase();  // normalize menu name

            if (itemName.equals(fName))
            {
                return true;
            }
        }
        return false;
    }


    public double getPriceByName(String Name)
    {
        for(Item item : Menu)
        {
            if(item.getName().equals(Name))
            {
                return item.getPrice();
            }
        }
        System.out.println("Item Not avavilabe");
        return 0.0;
    }

    public String getItemById(int n)
    {
        for(Item item : Menu)
        {
            if(item.getId()==n)
            {
                return item.getName();
            }
        }
        return "Id not found";
    }

}