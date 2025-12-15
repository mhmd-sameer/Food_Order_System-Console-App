import java.util.*;
public class CustomerServices{
    List<Customer> customers = new ArrayList<>();

    public Users register(String Name, String Email,String Password,Roles Role)
    {
        for(Users customer : customers)
        {
            if(customer.getEmail().equals(Email))
            {
                System.out.println("Admin already registered");
                return null;
            }
        }
        Customer cu = new Customer(Name,Email,Password,Role);
        customers.add(cu);
        System.out.println("Admin registered Successfully");
        return cu;      
    }
    public Users logIn(String Email,String Password)
    {
        for(Users customer: customers)
        {
            if(customer.getEmail().equals(Email) && customer.getPassword().equals(Password))
            {
                System.out.println("User loggedIn successfully");
                return customer;
            }
        }
        System.out.println("Wrong Credentials");
        return null;
    }
    public List<Customer> getCustomers()
    {
        return customers;
    }
}