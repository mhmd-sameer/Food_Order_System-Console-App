import java.util.*;
public class OrderServices{
    private final Map<Users,List<Order>> orders = new HashMap<>();
    private final ItemServices item = new ItemServices();
    double total=0;
    public void placeOrder(Users customer, List<Order> orderList)
    {
        orders.put(customer,orderList);
        
        
        System.out.println("Order Placed Successfully");

    }

    public void viewOrder()
    {
        
        for( Map.Entry<Users,List<Order>> e : orders.entrySet())
        {
            System.out.println("Customer Name :" + e.getKey().getName());
            List<Order> curOrders = e.getValue();
            if(curOrders.isEmpty()) System.out.println("Order list is empty");
            for(Order or : curOrders)
            {
                System.out.println("Food Name : "+or.getName());
                System.out.println("Quanityt : "+or.getQuantity());
            }
            System.out.println("====================");
        }
    }
    // public double getTotal(Users cust)
    // {
    //     List<Order> curOrder =null;
    //     for(Map.Entry<Users,List<Order>> e : orders.entrySet())
    //     {
    //         Users user = e.getKey();
    //         if(user==cust)
    //         {
    //             curOrder = new ArrayList<>(e.getValue());
    //             break;
    //         }
    //     }
    //     if(curOrder==null)
    //     {
    //         System.out.println("No order is placed");
    //         return 0;
    //     }
    //     for(Order or : curOrder)
    //     {
    //         total+=or.getQuantity() * item.getPriceByName(or.getName());
    //     }
    //     return total;
    // }

}