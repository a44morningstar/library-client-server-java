import java.util.*;

public abstract class User {
    public UUID userID;
    private String password;

    public User (UUID userID, String password) {
        this.userID = userID;
        this.password = password;
    }

    public boolean checkPassword (String password) {
        return password.equals(this.password);
    }
}
