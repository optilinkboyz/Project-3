

public class UserAccount
{
    private String username;
    private String password;
    private boolean locked;
    
    public UserAccount(String username, String password){
        this.username = username;
        this.password = password;
        this.locked = false;
    }
    
    public boolean login(String username, String password){
        if(locked){
            return false;
        } else{
            return this.username.equals(username) && this.password.equals(password);
        }
    }
    
    public void lock(){
        locked = true;
    }
}