public class Users{
    String Name;
    String Email;
    String Password;
    Roles Role;

    public Users(String Name,String Email,String Password,Roles role)
    {
        this.Name = Name;
        this.Email = Email;
        this.Password = Password;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public Roles getRole() {
        return Role;
    }

    public void setRole(Roles Role) {
        this.Role = Role;
    }
}