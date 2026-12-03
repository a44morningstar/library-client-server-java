import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.json.*;

public class Client {
    JFrame frame;
    Font bigF = new Font("serif", Font.BOLD, 50);
    Font notSoBigF = new Font("serif", Font.BOLD, 20);
    Font smolF = new Font("serif", Font.BOLD, 15);
    JTextField fnText;
    JTextField lnText;
    JTextField phText;
    JTextField passText;
    JTextField uidText;
    JTextField nameText;
    JTextField authText;
    Socket socket;
    BufferedReader reader;
    PrintWriter writer;
    UUID userID;

    private void setUpNetworking() {
        try {
            socket = new Socket("localhost", 4999);
            InputStreamReader streamReader = new InputStreamReader(socket.getInputStream());
            reader = new BufferedReader(streamReader);
            writer = new PrintWriter(socket.getOutputStream());
            System.out.println("networking established");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void buildFrame() {
        frame.dispose();
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,600);
        frame.setVisible(true);
    }

    public void WelcomePage() {
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BorderLayout layout = new BorderLayout();
        JPanel welcomePanel = new JPanel(layout);
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
        Box labelBox = new Box(BoxLayout.Y_AXIS);

        JLabel welcomeLabel1 = new JLabel("Welcome");
        welcomeLabel1.setFont(bigF);
        labelBox.add(welcomeLabel1);
        welcomeLabel1.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel welcomeLabel2 = new JLabel("to the Library");
        welcomeLabel2.setFont(notSoBigF);
        labelBox.add(welcomeLabel2);
        welcomeLabel2.setAlignmentX(Component.CENTER_ALIGNMENT);

        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridBagLayout());
        JButton logIn = new JButton("    Log in   ");
        logIn.setFont(notSoBigF);
        logIn.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonBox.add(logIn);
        logIn.addActionListener(new LogInListener());
        JLabel breakLabel = new JLabel("------or------");
        breakLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        breakLabel.setFont(notSoBigF);
        buttonBox.add(breakLabel);
        JButton signIn = new JButton("   Sign in   ");
        signIn.setAlignmentX(Component.CENTER_ALIGNMENT);
        signIn.setFont(notSoBigF);
        buttonBox.add(signIn);
        signIn.addActionListener(new SignInListener());

        welcomePanel.add(BorderLayout.NORTH, labelBox);
        welcomePanel.add(BorderLayout.SOUTH, buttonBox);
        frame.getContentPane().add(welcomePanel);
        frame.setSize(600,600);
        frame.setVisible(true);
    }

    public class SignInListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JPanel sigInPanel = new JPanel();
            sigInPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            JLabel infLabel = new JLabel("Please, enter your information: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            sigInPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("First name: ", labelBox);
            addLabel("Last name: ", labelBox);
            addLabel("Phone number: ", labelBox);
            addLabel("Set your password: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            JButton signInButton = new JButton("Sign in");
            signInButton.setFont(notSoBigF);
            signInButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            signInButton.addActionListener(new Register());

            fnText = new JTextField(10);
            addTextField(fnText, textFieldBox);
            lnText = new JTextField(10);
            addTextField(lnText, textFieldBox);
            phText = new JTextField(10);
            addTextField(phText, textFieldBox);
            passText = new JTextField(10);
            addTextField(passText, textFieldBox);
            textFieldBox.add(signInButton);
            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);

            frame.getContentPane().add(sigInPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public void addLabel(String name, Box box) {
        JLabel label = new JLabel(name);
        label.setFont(notSoBigF);
        box.add(label);
        JLabel labelB = new JLabel("\n");
        labelB.setFont(notSoBigF);
        box.add(labelB);
    }

    public void addTextField(JTextField text, Box box) {
        text.setFont(notSoBigF);
        JLabel label = new JLabel("\n");
        label.setFont(smolF);
        box.add(text);
        box.add(label);
    }

    public class Register implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            String FirstName = fnText.getText();
            String LastName = lnText.getText();
            String Phone = phText.getText();
            String Password = passText.getText();
            JsonObject object = Json.createObjectBuilder()
                    .add("op", "reg")
                    .add("firstName", FirstName)
                    .add("lastName", LastName)
                    .add("phone", Phone)
                    .add("password", Password)
                    .build();
            writer.println(object.toString());
            writer.flush();
            buildFrame();
            JLabel label = new JLabel("Signed in successfully!");
            label.setFont(bigF);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel idText = new JLabel("Here is your UID, please, remember it!");
            idText.setFont(notSoBigF);
            idText.setAlignmentX(Component.CENTER_ALIGNMENT);
            uidText = new JTextField(10);
            uidText.setFont(notSoBigF);
            uidText.setAlignmentX(Component.CENTER_ALIGNMENT);
            uidText.setEditable(false);
            try {
                String fromString = reader.readLine();
                userID = UUID.fromString(fromString);
                uidText.setText(fromString);
            } catch (IOException e) {
                e.printStackTrace();
            }
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(50,50,200,50));
            panel.add(BorderLayout.NORTH, label);
            panel.add(BorderLayout.SOUTH, idText);
            JLabel labelB = new JLabel(" ");
            labelB.setFont(bigF);
            labelB.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(labelB);
            panel.add(BorderLayout.SOUTH, uidText);
            JPanel panel1 = new JPanel();
            panel1.setBorder(BorderFactory.createEmptyBorder(50,430,150,50));
            JButton returnButton =new JButton("Return");
            returnButton.addActionListener(new returnListener());
            returnButton.setFont(notSoBigF);
            returnButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            panel1.add(BorderLayout.EAST, returnButton);
            frame.getContentPane().add(panel);
            frame.getContentPane().add(BorderLayout.SOUTH, panel1);
        }
    }

    public class returnListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            frame.dispose();
            WelcomePage();
        }
    }

    public class LogInListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JPanel sigInPanel = new JPanel();
            sigInPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            JLabel infLabel = new JLabel("Please, enter your ID and password: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            sigInPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,200,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("UID: ", labelBox);
            addLabel("Password: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            uidText = new JTextField(20);
            addTextField(uidText, textFieldBox);
            passText = new JTextField(20);
            addTextField(passText, textFieldBox);
            JButton logInButton = new JButton("Log in");
            logInButton.setFont(notSoBigF);
            logInButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            logInButton.addActionListener(new LogIn());
            textFieldBox.add(logInButton);
            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);
            frame.getContentPane().add(sigInPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public class LogIn implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            String Password = passText.getText();
            String UID = uidText.getText();
            System.out.println(UID+" "+Password);
            JsonObject obj = Json.createObjectBuilder()
                    .add("op", "login")
                    .add("UID", UID)
                    .add("password", Password)
                    .build();
            writer.println(obj.toString());
            writer.flush();
            try {
                JsonReader Jreader = Json.createReader(new StringReader(reader.readLine()));
                JsonObject msg = Jreader.readObject();
                Jreader.close();
                if (msg.getString("tf").equals("true")) {
                    if (msg.getString("role").equals("reader")) {
                        userID = UUID.fromString(UID);
                        ReaderDoThings(userID);
                    } else {
                        LibrarianDoThings();
                    }
                } else {
                    JLabel label = new JLabel();
                    if (msg.getString("role").equals("password")) {
                        label.setText("Wrong password");
                    } else {
                        label.setText("UID doesn't exist");
                    }
                    buildFrame();
                    JPanel panel = new JPanel();
                    label.setFont(bigF);
                    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
                    panel.setBorder(BorderFactory.createEmptyBorder(100,50,300,50));
                    panel.add(BorderLayout.CENTER, label);
                    label.setAlignmentX(Component.CENTER_ALIGNMENT);
                    JButton returnButton =new JButton("Return");
                    returnButton.addActionListener(new LogInListener());
                    returnButton.setFont(notSoBigF);
                    JPanel panel1 = new JPanel();
                    panel1.setBorder(BorderFactory.createEmptyBorder(450,50,50,50));
                    panel1.add(BorderLayout.SOUTH, returnButton);
                    frame.getContentPane().add(BorderLayout.NORTH, panel);
                    frame.getContentPane().add(BorderLayout.SOUTH, panel1);
                }
        } catch (Exception e) {
            e.printStackTrace();
            }
        }
    }

    public void addButton(JButton button, Box box, ActionListener actionListener) {
        button.setFont(notSoBigF);
        box.add(button);
        button.addActionListener(actionListener);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel labelB = new JLabel("\n");
        labelB.setFont(notSoBigF);
        box.add(labelB);
    }

    public static void main(String[] args) {
        Client client = new Client();
        client.go();
    }

    public void go() {
        setUpNetworking();
        Scanner x = new Scanner(System.in);
        WelcomePage();
    }

    public void ReaderDoThings(UUID userID) {
        buildFrame();

        JPanel UserPanel = new JPanel();
        UserPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
        JLabel infLabel = new JLabel("Hello, User");
        infLabel.setFont(bigF);
        infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        UserPanel.add(BorderLayout.NORTH,infLabel);

        JPanel boxPanel = new JPanel();
        boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,100,10));

        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        JButton accInfButton = new JButton("Check account information");
        addButton(accInfButton, buttonBox, new accInfListener());
        JButton addBookButton = new JButton("         Add a new book         ");
        addButton(addBookButton, buttonBox, new addBookListener());
        JButton bookListButton = new JButton("         Get the book list        ");
        addButton(bookListButton, buttonBox, new bookListListener());
        JButton returnButton = new JButton("                  Exit                    ");
        addButton(returnButton, buttonBox, new returnListener());
        boxPanel.add(BorderLayout.CENTER, buttonBox);

        frame.getContentPane().add(BorderLayout.NORTH, UserPanel);
        frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
    }

    public class accInfListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JPanel accInfPanel = new JPanel();
            accInfPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            JLabel infLabel = new JLabel("Here is your account information: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            accInfPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,120,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("First name: ", labelBox);
            addLabel("Last name: ", labelBox);
            addLabel("Phone number: ", labelBox);
            addLabel("UID: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            JButton returnButton = new JButton("Return");
            returnButton.setFont(notSoBigF);
            returnButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            returnButton.addActionListener(new readerReturn());

            JsonObject object = Json.createObjectBuilder()
                    .add("op", "accInf")
                    .add("UID", String.valueOf(userID))
                    .build();
            writer.println(object);
            writer.flush();
            try {
                JsonReader Jreader = Json.createReader(new StringReader(reader.readLine()));
                JsonObject msg = Jreader.readObject();
                Jreader.close();
                fnText = new JTextField(25);
                addTextField(fnText, textFieldBox);
                fnText.setEditable(false);
                fnText.setText(msg.getString("firstName"));
                lnText = new JTextField(25);
                addTextField(lnText, textFieldBox);
                lnText.setEditable(false);
                lnText.setText(msg.getString("lastName"));
                phText = new JTextField(25);
                addTextField(phText, textFieldBox);
                phText.setEditable(false);
                phText.setText(msg.getString("phone"));
                uidText = new JTextField(25);
                addTextField(uidText, textFieldBox);
                uidText.setEditable(false);
                uidText.setText(msg.getString("UID"));
                passText = new JTextField(25);
                textFieldBox.add(returnButton);
            } catch (Exception e) {
                e.printStackTrace();
            }

            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);

            frame.getContentPane().add(accInfPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public class addBookListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JPanel addBookPanel = new JPanel();
            addBookPanel.setBorder(BorderFactory.createEmptyBorder(100,10,150,10));
            JLabel infLabel = new JLabel("Please, enter the following information: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            addBookPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,200,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("The book's name: ", labelBox);
            addLabel("The book's author: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            nameText = new JTextField(10);
            addTextField(nameText, textFieldBox);
            authText = new JTextField(10);
            addTextField(authText, textFieldBox);
            JButton addButton = new JButton("Add a book");
            addButton.setFont(notSoBigF);
            addButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            addButton.addActionListener(new addBook());
            textFieldBox.add(addButton);
            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);
            frame.getContentPane().add(addBookPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public class bookListListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JLabel label = new JLabel("Here are the books you have read: ");
            label.setFont(notSoBigF);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            JPanel panel = new JPanel();
            panel.setBorder(BorderFactory.createEmptyBorder(50,50,50,50));
            panel.add(BorderLayout.NORTH, label);
            JTextArea textArea = new JTextArea(15,40);
            textArea.setFont(smolF);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setEditable(false);

            JScrollPane scroller = new JScrollPane(textArea);
            scroller.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
            scroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            panel.add(BorderLayout.CENTER, scroller);
            JLabel label1 = new JLabel("Good job, keep it up!");
            label1.setFont(notSoBigF);
            label1.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(BorderLayout.SOUTH, label1);
            JButton returnButton =new JButton("Return");
            returnButton.addActionListener(new readerReturn());
            returnButton.setFont(notSoBigF);
            JPanel panel1 = new JPanel();
            panel1.setBorder(BorderFactory.createEmptyBorder(30,450,50,50));
            panel1.add(returnButton);
            frame.getContentPane().add(BorderLayout.SOUTH, panel1);
            frame.getContentPane().add(panel);

            JsonObject object = Json.createObjectBuilder()
                    .add("op", "listOfBooks")
                    .add("UID", String.valueOf(userID))
                    .build();
            writer.println(object);
            writer.flush();
            try {
                JsonReader Jreader = Json.createReader(new StringReader(reader.readLine()));
                JsonArray msg = Jreader.readArray();
                Jreader.close();
                List<JsonObject> jsBookList = new ArrayList<>();
                for (JsonValue jsonValue:msg) {
                    if (jsonValue.getValueType()==JsonValue.ValueType.OBJECT) {
                        JsonObject object1 = (JsonObject) jsonValue;
                        jsBookList.add(object1);
                    }
                }
                for (JsonObject object1:jsBookList) {
                    textArea.append("Name: "+ object1.getString("name")+", ");
                    textArea.append("Author: "+ object1.getString("author")+"\n");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class addBook implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            String Name = nameText.getText();
            String Author = authText.getText();

            JsonObject object = Json.createObjectBuilder()
                    .add("op", "addRead")
                    .add("UID", String.valueOf(userID))
                    .add("name", Name)
                    .add("author", Author)
                    .build();
            writer.println(object);
            writer.flush();
            try {
                JsonReader Jreader = Json.createReader(new StringReader(reader.readLine()));
                JsonObject msg = Jreader.readObject();
                Jreader.close();
                if (msg.getString("ans").equals("yes")) {
                    System.out.println(msg.getString("text"));
                } else {
                    System.out.println("There is no such user");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            buildFrame();
            JLabel label = new JLabel("The book was");
            label.setFont(bigF);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel label1 = new JLabel("added successfully!");
            label1.setFont(bigF);
            label1.setAlignmentX(Component.CENTER_ALIGNMENT);
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(50,50,150,50));
            panel.add(BorderLayout.NORTH, label);
            panel.add(BorderLayout.NORTH,label1);
            JPanel panel1 = new JPanel();
            panel1.setBorder(BorderFactory.createEmptyBorder(50,50,100,50));
            JButton returnButton =new JButton("       Return       ");
            returnButton.addActionListener(new readerReturn());
            returnButton.setFont(notSoBigF);
            JLabel label3 = new JLabel("         ");
            label3.setFont(bigF);
            label3.setAlignmentX(Component.CENTER_ALIGNMENT);
            JButton addButton =new JButton("Add another one");
            addButton.addActionListener(new addBookListener());
            addButton.setFont(notSoBigF);

            panel1.add(BorderLayout.WEST, addButton);
            panel1.add(label3);
            panel1.add(BorderLayout.EAST, returnButton);
            frame.getContentPane().add(panel);
            frame.getContentPane().add(BorderLayout.SOUTH, panel1);
        }
    }

    public class readerReturn implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            frame.dispose();
            ReaderDoThings(userID);
        }
    }

    public void LibrarianDoThings() {
        buildFrame();

        JPanel UserPanel = new JPanel();
        UserPanel.setLayout(new BoxLayout(UserPanel, BoxLayout.Y_AXIS));
        UserPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
        JLabel infLabel = new JLabel("Welcome back");
        infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        UserPanel.add(BorderLayout.NORTH,infLabel);
        JLabel infLabel1 = new JLabel("\nOh, Mighty one");
        infLabel.setFont(bigF);
        infLabel1.setFont(notSoBigF);
        infLabel1.setAlignmentX(Component.CENTER_ALIGNMENT);
        UserPanel.add(BorderLayout.NORTH, infLabel1);

        JPanel boxPanel = new JPanel();
        boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,100,10));

        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        JButton accInfButton = new JButton(" Get the list of users ");
        addButton(accInfButton, buttonBox, new listOfUsers());
        JButton addBookButton = new JButton("   Check user's info   ");
        addButton(addBookButton, buttonBox, new checkUser());
        JButton bookListButton = new JButton("Add a book to a user");
        addButton(bookListButton, buttonBox, new addBookLibrListener());
        JButton returnButton = new JButton("             Exit               ");
        addButton(returnButton, buttonBox, new returnListener());
        boxPanel.add(BorderLayout.CENTER, buttonBox);

        frame.getContentPane().add(BorderLayout.NORTH, UserPanel);
        frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
    }

    public class listOfUsers implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JLabel label = new JLabel("Here is the information: ");
            label.setFont(notSoBigF);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            JPanel panel = new JPanel();
            panel.setBorder(BorderFactory.createEmptyBorder(50,50,50,50));
            panel.add(BorderLayout.NORTH, label);
            JTextArea textArea = new JTextArea(15,40);
            textArea.setFont(smolF);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setEditable(false);

            JsonObject object = Json.createObjectBuilder()
                    .add("op","listOfUsers")
                    .build();
            writer.println(object);
            writer.flush();
            try {
                String n = reader.readLine();
                textArea.setText(n);
                System.out.println(n);
            } catch (Exception e) {
                e.printStackTrace();
            }

            JScrollPane scroller = new JScrollPane(textArea);
            scroller.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
            scroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            panel.add(BorderLayout.CENTER, scroller);
            JButton returnButton =new JButton("Return");
            returnButton.addActionListener(new librReturn());
            returnButton.setFont(notSoBigF);
            JPanel panel1 = new JPanel();
            panel1.setBorder(BorderFactory.createEmptyBorder(30,450,50,50));
            panel1.add(returnButton);

            frame.getContentPane().add(BorderLayout.SOUTH, panel1);
            frame.getContentPane().add(panel);
        }
    }

    public class addBookLibrListener implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();
            JPanel addBookPanel = new JPanel();
            addBookPanel.setBorder(BorderFactory.createEmptyBorder(100,10,150,10));
            JLabel infLabel = new JLabel("Please, enter the following information: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            addBookPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("User's ID: ", labelBox);
            addLabel("The book's name: ", labelBox);
            addLabel("The book's author: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            uidText = new JTextField(20);
            addTextField(uidText, textFieldBox);
            nameText = new JTextField(20);
            addTextField(nameText, textFieldBox);
            authText = new JTextField(20);
            addTextField(authText, textFieldBox);
            JButton addButton = new JButton("Add a book");
            addButton.setFont(notSoBigF);
            addButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            addButton.addActionListener(new addBookLibr());
            textFieldBox.add(addButton);
            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);
            frame.getContentPane().add(addBookPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public class addBookLibr implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            String UID = uidText.getText();
            String Name = nameText.getText();
            String Author = authText.getText();
            JsonObject object = Json.createObjectBuilder()
                    .add("op", "addLibr")
                    .add("UID", UID)
                    .add("name", Name)
                    .add("author", Author)
                    .build();
            writer.println(object);
            writer.flush();

            buildFrame();
            JLabel label = new JLabel("The book was");
            label.setFont(bigF);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel label1 = new JLabel("added successfully!");
            label1.setFont(bigF);
            label1.setAlignmentX(Component.CENTER_ALIGNMENT);
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(50,50,150,50));
            panel.add(BorderLayout.NORTH, label);
            panel.add(BorderLayout.NORTH,label1);
            JPanel panel1 = new JPanel();
            panel1.setBorder(BorderFactory.createEmptyBorder(50,50,100,50));
            JButton returnButton =new JButton("       Return       ");
            returnButton.addActionListener(new librReturn());
            returnButton.setFont(notSoBigF);
            JLabel label3 = new JLabel("         ");
            label3.setFont(bigF);
            label3.setAlignmentX(Component.CENTER_ALIGNMENT);
            JButton addButton =new JButton("Add another one");
            addButton.addActionListener(new addBookListener());
            addButton.setFont(notSoBigF);

            panel1.add(BorderLayout.WEST, addButton);
            panel1.add(label3);
            panel1.add(BorderLayout.EAST, returnButton);
            frame.getContentPane().add(panel);
            frame.getContentPane().add(BorderLayout.SOUTH, panel1);
        }
    }

    public class getTheInf implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            String UID = uidText.getText();
            JsonObject object = Json.createObjectBuilder()
                    .add("op", "checkInf")
                    .add("UID", UID)
                    .build();
            writer.println(object);
            writer.flush();

            buildFrame();
            JPanel accInfPanel = new JPanel();
            accInfPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            JLabel infLabel = new JLabel("Here is user's information: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            accInfPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,120,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("First name: ", labelBox);
            addLabel("Last name: ", labelBox);
            addLabel("Phone number: ", labelBox);
            addLabel("UID: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            JButton returnButton = new JButton("Return");
            returnButton.setFont(notSoBigF);
            returnButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            returnButton.addActionListener(new librReturn());

            try {
                JsonReader Jreader = Json.createReader(new StringReader(reader.readLine()));
                JsonObject msg = Jreader.readObject();
                Jreader.close();
                fnText = new JTextField(25);
                addTextField(fnText, textFieldBox);
                fnText.setEditable(false);
                fnText.setText(msg.getString("firstName"));
                lnText = new JTextField(25);
                addTextField(lnText, textFieldBox);
                lnText.setEditable(false);
                lnText.setText(msg.getString("lastName"));
                phText = new JTextField(25);
                addTextField(phText, textFieldBox);
                phText.setEditable(false);
                phText.setText(msg.getString("phone"));
                uidText = new JTextField(25);
                addTextField(uidText, textFieldBox);
                uidText.setEditable(false);
                uidText.setText(msg.getString("UID"));
                passText = new JTextField(25);
                textFieldBox.add(returnButton);
            } catch (Exception e) {
                e.printStackTrace();
            }

            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);

            frame.getContentPane().add(accInfPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public class checkUser implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            buildFrame();

            JPanel sigInPanel = new JPanel();
            sigInPanel.setBorder(BorderFactory.createEmptyBorder(50,10,150,10));
            JLabel infLabel = new JLabel("Please, enter user's ID: ");
            infLabel.setFont(notSoBigF);
            infLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            sigInPanel.add(BorderLayout.NORTH,infLabel);
            JPanel boxPanel = new JPanel();
            boxPanel.setBorder(BorderFactory.createEmptyBorder(50,10,200,10));
            Box labelBox = new Box(BoxLayout.Y_AXIS);
            Box textFieldBox = new Box(BoxLayout.Y_AXIS);
            addLabel("User's ID: ", labelBox);
            JLabel label1 = new JLabel(" ");
            label1.setFont(notSoBigF);
            labelBox.add(label1);
            uidText = new JTextField(20);
            addTextField(uidText, textFieldBox);
            JButton getTheInfButton = new JButton("Get the information");
            getTheInfButton.setFont(notSoBigF);
            getTheInfButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
            getTheInfButton.addActionListener(new getTheInf());
            textFieldBox.add(getTheInfButton);
            boxPanel.add(BorderLayout.WEST, labelBox);
            boxPanel.add(BorderLayout.EAST, textFieldBox);

            frame.getContentPane().add(sigInPanel);
            frame.getContentPane().add(BorderLayout.SOUTH, boxPanel);
        }
    }

    public class librReturn implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            frame.dispose();
            LibrarianDoThings();
        }
    }
}
