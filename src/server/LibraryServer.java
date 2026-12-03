import java.io.*;
import java.net.*;
import java.util.*;
import javax.json.*;

public class LibraryServer {
    Map<UUID, User> userMap;
    LibraryServer server;

    LibraryServer() {
        userMap = new HashMap<UUID, User>();
    }

    public class ClientHandler implements Runnable {
        BufferedReader reader;
        Socket socket;

        public ClientHandler (Socket clientSocket) {
            try {
                socket = clientSocket;
                InputStreamReader isReader = new InputStreamReader(socket.getInputStream());
                reader = new BufferedReader(isReader);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void run() {
            String message;
            String operation;
            server = new LibraryServer();
            String superSecretID = "f000aa01-0451-4000-b000-000000000000";
            String Lpassword = "immalibrarian";
            Librarian librarian = new Librarian(UUID.fromString(superSecretID), Lpassword, (HashMap<UUID, User>) server.userMap);
            server.userMap.put(librarian.userID, librarian);
            try {
                PrintWriter writer = new PrintWriter(socket.getOutputStream());
                while ((message = reader.readLine()) != null) {
                    JsonReader Jreader = Json.createReader(new StringReader(message));
                    JsonObject object = Jreader.readObject();
                    Jreader.close();
                    operation = object.getString("op");
                    System.out.println(message);
                    switch(operation) {
                        case "reg":
                            UUID userID = register(object, server);
                            try {
                                writer.println(userID);
                                writer.flush();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            break;
                        case "login":
                            String fromString = object.getString("UID");
                            userID =  UUID.fromString(fromString);
                            if (server.userMap.containsKey(userID)) {
                                var user = server.userMap.get(userID);
                                if (user.checkPassword(object.getString("password"))) {
                                    if (user instanceof Librarian) {
                                        JsonObject obj = Json.createObjectBuilder()
                                                .add("tf", "true")
                                                .add("role", "libr")
                                                .build();
                                        writer.println(obj.toString());
                                        writer.flush();
                                    } else {
                                        JsonObject obj = Json.createObjectBuilder()
                                                .add("tf", "true")
                                                .add("role", "reader")
                                                .build();
                                        writer.println(obj.toString());
                                        writer.flush();
                                    }
                                } else {
                                    JsonObject obj = Json.createObjectBuilder()
                                            .add("tf", "false")
                                            .add("role", "password")
                                            .build();
                                    writer.println(obj.toString());
                                    writer.flush();
                                }
                            } else {
                                JsonObject obj = Json.createObjectBuilder()
                                        .add("tf", "false")
                                        .add("role", "login")
                                        .build();
                                writer.println(obj.toString());
                                writer.flush();
                            }
                            break;
                        case "checkInf":
                            fromString = object.getString("UID");
                            userID = UUID.fromString(fromString);
                            JsonObject obj = librarian.checkInfo(userID);
                            writer.println(obj);
                            writer.flush();
                            break;
                        case "addLibr":
                            fromString = object.getString("UID");
                            userID = UUID.fromString(fromString);
                            obj = librarian.addBook(object);
                            writer.println(obj);
                            writer.flush();
                            break;
                        case "listOfUsers":
                            JsonArray jsUserList = librarian.listOfUsers();
                            writer.println(jsUserList);
                            writer.flush();
                            break;
                        case "accInf":
                            fromString = object.getString("UID");
                            userID = UUID.fromString(fromString);
                            var user = server.userMap.get(userID);
                            Reader readUser = (Reader) user;
                            obj = readUser.checkInfo();
                            writer.println(obj);
                            writer.flush();
                            break;
                        case "addRead":
                            fromString = object.getString("UID");
                            userID = UUID.fromString(fromString);
                            user = server.userMap.get(userID);
                            readUser = (Reader) user;
                            obj = readUser.addBook(object);
                            writer.println(obj);
                            writer.flush();
                            break;
                        case "listOfBooks":
                            fromString = object.getString("UID");
                            userID = UUID.fromString(fromString);
                            user = server.userMap.get(userID);
                            readUser = (Reader) user;
                            JsonArray jsBookList = readUser.bookList();
                            writer.println(jsBookList);
                            writer.flush();
                            break;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public UUID register(JsonObject object, LibraryServer server) {
        UUID userID = java.util.UUID.randomUUID();
        while (server.userMap.containsKey(userID)) {
            userID = java.util.UUID.randomUUID();
        }
        Reader reader = new Reader(object.getString("firstName"), object.getString("lastName"), object.getString("phone"), userID, object.getString("password"));
        server.userMap.put(userID, reader);
        return userID;
    }

    public static void main(String[] args) {
        LibraryServer server = new LibraryServer();
        server.go();
    }

    public void go() {
        try {
            ServerSocket serverSocket = new ServerSocket(4999);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                PrintWriter writer = new PrintWriter(clientSocket.getOutputStream());

                Thread t = new Thread(new ClientHandler(clientSocket));
                t.start();
                System.out.println("got a connection");
            }
        }catch (Exception e) {
            e.printStackTrace();
        }

    }
}
