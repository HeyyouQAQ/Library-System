public class Staff extends User {

    private String name;
    private int hoursWorked;
    private double salary;
  
    //constructor
    public Staff(String userID, String password, String role, String name, int hoursWorked, double salary){
        super(userID, password, role);
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.salary = salary;
    }

    //setter
    public void setName(String name){
        this.name = name;
    }
    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    
      public void setSalary(double salary) {
        this.salary = salary;
    }

    //getters
    public String getName(){
        return this.name;
    }

    public int getHoursWorked(){
        return this.hoursWorked;
    }

    public double getSalary(){
        return this.salary;
    }
    
}