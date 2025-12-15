import java.util.*;
public class Main{
    private static final AdminServices admin = new AdminServices();
    private static final ItemServices item = new ItemServices();
    private static final CustomerServices customer = new CustomerServices();
    private static final OrderServices order = new OrderServices();
    private static final List<Admin> adminList = admin.getAdmins();
    private static final List<Customer> customerList = customer.getCustomers();
    public static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        {
            
           while (true) { 
                System.out.println("=========================");
                System.out.println("Hello, Welcome to Food Ordering Website\n Please Select User type\n 1.Admin\n 2.Customer\n 3.Exit");
                System.out.print("Enter Option : ");
                int n = sc.nextInt();

                switch(n)
                {
                    case 1 :
                        adminEntry();
                        break;
                    
                    case 2:
                        customerEntry();
                        break;

                    case 3:
                        System.exit(0);
                    default :
                        System.out.println("Invalid Option");
                        break;
                    
                }
           }
        }
    }
    public static void adminEntry()
    {
        System.out.println("=========================");
        System.out.println("Welcome to the admin Page\n 1.register\n 2.SignIn");
        System.out.print("Enter option : ");
        int n = sc.nextInt();

        switch(n)
        {
            case 1:
                System.out.println("=========================");
                System.out.println("Enter the below Credentials");
                sc.nextLine();
                System.out.print("Enter Name: ");
                String Name = sc.nextLine();
                System.out.println();
                System.out.print("Enter Email: ");
                String Email = sc.nextLine();
                System.out.println();
                System.out.print("Enter Password: ");
                String Password = sc.nextLine();
                System.out.println();

                admin.register(Name, Email, Password, Roles.Admin);
                adminOperations();
                break;
            
            case 2:
                sc.nextLine();
                System.out.println("=========================");
                System.out.println("To LogIn");
                System.out.print("Enter Email : ");
                String LogEmail = sc.nextLine();

                System.out.print("Enter Password : ");
                String LogPassword = sc.nextLine();

                admin.logIn(LogEmail,LogPassword);
                adminOperations();
                break;
            default :
                System.out.println("Invalid option");
                break;
        }

    }
    public static void adminOperations()
    {
        while (true) { 
            System.out.println("=========================");
            System.out.println("1. Display Users");
            System.out.println("2. View Menu");
            System.out.println("3. Add Item");
            System.out.println("4. Remove Item");
            System.out.println("5. View Orders");
            System.out.println("6. Logout");
            System.out.print("Enter Option : ");
            int n = sc.nextInt();

            switch(n)
            {
                case 1:

                    for(Admin ad : adminList)
                    {
                        System.out.println("Admin Name : "+" " + ad.Name);
                        System.out.println("Admin Email : "+" " + ad.Email);
                        System.out.println();
                    }
                    break;
                case 2:
                    List<Item> Menu = item.getMenu();

                    for(Item it : Menu)
                    {
                        System.out.println("Item Id : "+" "+it.getId());
                        System.out.println("Item Name : "+" "+it.getName());
                        System.out.println("Item Price :"+" "+it.getPrice());
                    }
                    break;
                
                case 3:
                    System.out.print("Enter Item id : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Item name : ");
                    String Name = sc.nextLine();
                    System.out.print("\nEnter Item Price : ");
                    double Price = sc.nextDouble();

                    System.out.println(item.addItem(id,Name, Price));

                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter Item Name :");
                    String ItemName = sc.nextLine();

                    System.out.println(item.removeItem(ItemName));
                    break;
                
                case 5:
                    order.viewOrder();
                    break;
                
                    
                case 6:
                    return ;

                default :
                    System.out.println("invalid Option");
                    break;
            }
        }
        
    }
    public static void customerEntry()
    {
        System.out.println("=============================");
        System.out.println("Welcome to the Customer Page\n 1.register\n 2.SignIn");
        System.out.print("Enter option : ");
        int n = sc.nextInt();

        switch(n)
        {
            case 1:
                System.out.println("=========================");
                System.out.println("Enter the below Credentials");
                sc.nextLine();
                System.out.print("Enter Name: ");
                String Name = sc.nextLine();
                System.out.println();
                System.out.print("Enter Email: ");
                String Email = sc.nextLine();
                System.out.println();
                System.out.print("Enter Password: ");
                String Password = sc.nextLine();
                System.out.println();

                Users cur = customer.register(Name, Email, Password, Roles.Customer);
                customerOperations(cur);
                break;
            
            case 2:
                sc.nextLine();
                System.out.println("=========================");
                System.out.println("To LogIn");
                System.out.print("Enter Email : ");
                String LogEmail = sc.nextLine();

                System.out.print("Enter Password : ");
                String LogPassword = sc.nextLine();

                Users cust = customer.logIn(LogEmail,LogPassword);
                customerOperations(cust);
                break;
            default :
                System.out.println("Invalid option");
                break;
        }
    }
    public static void customerOperations(Users cust)
    {
        while (true) { 
            System.out.println("=============================");
            System.out.println("1. Display Users");
            System.out.println("2. View Menu");
            System.out.println("3. Ready to order");
            System.out.println("4. Logout");
            System.out.print("Enter Option : ");
            int n = sc.nextInt();

            switch(n)
            {
                case 1:

                    for(Customer cu : customerList)
                    {
                        System.out.println("Customer Name : "+" " + cu.Name);
                        System.out.println("Customer Email : "+" " + cu.Email);
                        System.out.println();
                    }
                    break;
                case 2:
                    List<Item> Menu = item.getMenu();

                    for(Item it : Menu)
                    {
                        System.out.println("Item ID : "+" "+it.getId());
                        System.out.println("Item Name : "+" "+it.getName());
                        System.out.println("Item Price :"+" "+it.getPrice());
                    }
                    break;
                case 3:
                    System.out.println("Place your order : ");
                    
                    List<Order> orderList = new ArrayList<>();
                    while(true)
                    {
                        
                        System.out.println("Enter Food ID or 0 to exit : ");
                        int foodId = sc.nextInt();
                        sc.nextLine();

                        if(foodId==0)
                        {
                            break;
                        }

                        System.out.println("Enter the Quanitity (Max 100) : ");
                        int foodQuantity = sc.nextInt();

                        if(foodQuantity<=0 || foodQuantity>100)
                        {
                            System.out.println("Can not process that mush food");
                        }

                        orderList.add(new Order(foodId,item.getItemById(foodId),foodQuantity));

                    }
                    if(!orderList.isEmpty()) order.placeOrder(cust,orderList);
                    else System.out.println("No order is added");
                    break;

                case 4:
                    return ;
                default :
                    System.out.println("invalid Option");
                    break;
            }
        }
    }
}