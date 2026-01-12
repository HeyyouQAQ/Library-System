public class User{
    private String userID;
    private String password;
    private String role;

    public User(){
        this(" ", " ", " ");
    }
    
    public User(String userID, String password,String role){
        this.userID = userID;
        this.password = password;
        this.role = role;
    }

    //getters
    public String getUserID(){
        return userID;
    }

    public String getPassword(){
        return password;
    }

    public String getRole(){
        return role;
    }

    //setters
    public void setUserID(String userID){
        this.userID = userID;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void setRole(String role){
        this.role = role;
    }
}