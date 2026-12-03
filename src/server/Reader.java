import java.io.*;
import java.util.*;
import javax.json.*;

public class Reader extends User {
    public String firstName;
    public String lastName;
    public String phone;

    public Reader (String firstName, String lastName, String phone, UUID userID, String password) {
        super(userID, password);
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    ArrayList<String> NameList = new ArrayList<>();
    ArrayList<String> AuthorList = new ArrayList<>();

    public JsonObject addBook (JsonObject object) {
        NameList.add(object.getString("name"));
        AuthorList.add(object.getString("author"));
        JsonObject obj = Json.createObjectBuilder()
                .add("ans", "yes")
                .add("text", "The book was added successfully")
                .build();
        return obj;
    }

    public JsonObject checkInfo () {
        JsonObject obj = Json.createObjectBuilder()
                .add("ans", "yes")
                .add("firstName", firstName)
                .add("lastName", lastName)
                .add("phone", phone)
                .add("UID", String.valueOf(userID))
                .build();
        return obj;
    }

    public JsonArray bookList() {
        String jsonString = "[";
        for (int i = 0; i < NameList.size(); i++) {
            if (i== NameList.size()-1) {
                jsonString+="{\"name\":\""+NameList.get(i)+"\",\"author\":\"" +AuthorList.get(i)+"\"}]";
            } else {
                jsonString += "{\"name\":\"" + NameList.get(i) + "\",\"author\":\"" + AuthorList.get(i) + "\"},";
            }
        }
        JsonArray jsBookList = Json.createReader(new StringReader(jsonString)).readArray();
        return jsBookList;
    }
}
