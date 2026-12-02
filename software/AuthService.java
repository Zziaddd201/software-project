import java.util.ArrayList;

public class AuthService {

    private ArrayList<User> users = new ArrayList<>();
    private User currentUser;

    public AuthService() 
    {
        users.add(new User("owner", "Owner123", Role.OWNER));
        users.add(new User("employee", "Employee123", Role.BUSINESS_REP));
    }

    public boolean validPassword(String password)
    {
    if (password.length() < 8)
    {
        return false;
    }

    boolean hasLetter = false;
    boolean hasDigit = false;

    for (int i = 0; i < password.length(); i++)
    {
        if (Character.isLetter(password.charAt(i)))
        {
            hasLetter = true;
        }

        if (Character.isDigit(password.charAt(i)))
        {
            hasDigit = true;
        }
    }

    return hasLetter && hasDigit;
    }

    public boolean registerUser(String username, String password)
    {
    if (!isOwner())
    {
        return false;
    }

    if (username.trim().isEmpty() || !validPassword(password))
    {
        return false;
    }

    for (User user : users)
    {
        if (user.getUsername().equalsIgnoreCase(username))
        {
            return false;
        }
    }

    User newUser = new User(username, password, Role.BUSINESS_REP);
    users.add(newUser);

    return true;
    }

   public boolean login(String username, String password)
    {
    currentUser = null;

    for (User user : users)
    {
        if (user.getUsername().equalsIgnoreCase(username.trim()))
        {
            if (user.isLocked())
            {
                return false;
            }

            if (user.checkPassword(password))
            {
                user.resetAttempts();
                currentUser = user;
                return true;
            }
            else
            {
                user.incrementAttempts();
                return false;
            }
        }
    }

    return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isOwner() {
        return currentUser != null &&
               currentUser.getRole() == Role.OWNER;
    }

    public void logout() {
        currentUser = null;
    }
}