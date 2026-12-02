import java.time.LocalDateTime;

public class User 
{

    private String username;
    private String password;
    private Role role;
    private int failedAttempts;
    private LocalDateTime lockedUntil;

    public User(String username, String password,  Role role) 
    {
        this.username = username;
        this.password = password;
        this.role = role;
        this.failedAttempts = 0;
        this.lockedUntil = null;
    }

    public String getUsername() 
    {
        return username;
    }

    public String getPassword() 
    {
        return password;
    }

    public Role getRole() 
    {
        return role;
    }

    public int getFailedAttempts() 
    {
        return failedAttempts;
    }

    public boolean isLocked()
    {
        if (lockedUntil == null)
        {
            return false;
        }

        if (LocalDateTime.now().isBefore(lockedUntil))
        {
            return true;
        }

        unlockAccount();
        return false;
    }

    public void incrementAttempts() 
    {
        if (isLocked()) {
            return;
        }

        failedAttempts++;

        if (failedAttempts >= 3) 
        {
            lockedUntil = LocalDateTime.now().plusMinutes(5);
        }
    }

    public void resetAttempts() 
    {
        failedAttempts = 0;
    }

    public void unlockAccount() 
    {
        failedAttempts = 0;
        lockedUntil = null;
    }

    public boolean checkPassword(String password2) 
    {
        return password.equals(password2);
    }
}