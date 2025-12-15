import java.util.*;
public class AdminServices{
    List<Admin> admins = new ArrayList<>();
    
    public String register(String Name, String Email,String Password,Roles Role)
    {
        for(Users admin : admins)
        {
            if(admin.getEmail().equals(Email))
            {
                return "Admin already registered";
            }
        }
        Admin ad = new Admin(Name,Email,Password,Role);
        admins.add(ad);
        return "Admin registered Successfully";      
    }
    public String logIn(String Email,String Password)
    {
        for(Users admin: admins)
        {
            if(admin.getEmail().equals(Email) && admin.getPassword().equals(Password))
            {
                return "User loggedIn successfully";
            }
        }
        return "Wrong Email or Password";
    }
    public List<Admin> getAdmins()
    {
        return admins;
    }
}