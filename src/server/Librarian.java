import javax.json.*;
import java.util.*;

public class Librarian extends User {
    HashMap<UUID, User> userMap;
    public UUID userID;
    private String password;

    public Librarian(UUID userID, String password, HashMap<UUID, User> userMap) {
        super(userID, password);
        this.userID = userID;
        this.password = password;
        this.userMap=userMap;
    }

    public JsonObject checkInfo (UUID userID) {
        User user = userMap.get(userID);
        if (user instanceof Reader) {
            JsonObject obj = ((Reader)user).checkInfo();
            return obj;
        } else {
            JsonObject obj = Json.createObjectBuilder()
                    .add("ans", "no")
                    .add("text", "There is no such user")
                    .build();
            return obj;
        }
    }

    public JsonObject addBook (JsonObject object) {
        User user = userMap.get(UUID.fromString(object.getString("UID")));
        if (user instanceof Reader) {
            JsonObject obj = ((Reader)user).addBook(object);
            return obj;
        } else {
            System.out.println("There is no such user");
            JsonObject obj = Json.createObjectBuilder()
                    .add("ans", "no")
                    .add("text", "There is no such user")
                    .build();
            return obj;
        }
    }

    public JsonArray listOfUsers () {
        JsonArrayBuilder arrayBuilder = Json.createArrayBuilder();
            arrayBuilder.add(userMap.toString())
                    .add(" ");
        JsonArray jsUserList = arrayBuilder.build();
        return jsUserList;
    }
}
