

public class SafeUserAccount extends UserAccount
{
    private int failedAttempts;
    
    public SafeUserAccount(String uname, String pwd){
        super(uname, pwd);
        this.failedAttempts = 0;
    }
    
    @Override
    public boolean login(String username, String password){
        boolean loginSuccess = super.login(username,password);
        
        if(loginSuccess){
            failedAttempts = 0;
            return true;
        } else {
            failedAttempts++;
            
            if(failedAttempts >= 3){
                super.lock();
            }
            return false;
        }
    }
}