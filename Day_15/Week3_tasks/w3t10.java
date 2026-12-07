package Week3_tasks;
class EmployeeAccount{
    int employee_ID;
    String Username;
    private String password;
    String access_level;
    
    public EmployeeAccount(int employee_ID, String username, String password, String access_level) {
        this.employee_ID = employee_ID;
        Username = username;
        this.password = password;
        this.access_level = access_level;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    void UpdatePassword(String oldpassword ,String newpassword){
        if (getPassword()==oldpassword) {
            setPassword(newpassword);
            System.out.println("Password Updated Successfully");
            
        }else{
            System.out.println("Invalid password");
        }
    }
    void displayDetails(String password){
        if (getPassword()==password) {
            System.out.println("employee id : "+employee_ID+"\n username : "+Username+
                "\nAccess Level : "+access_level
            );
            
        }else{
            System.out.println("Invalid Password");
        }
    }
}

public class w3t10 {
    public static void main(String[] args) {
        EmployeeAccount empAcc=new EmployeeAccount(1, "Charan", "Snehithudu@143", "Manager");
        empAcc.displayDetails("Snehithudu@143");
    }
    
}
