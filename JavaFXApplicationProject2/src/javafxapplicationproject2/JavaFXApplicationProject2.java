package javafxapplicationproject2;

import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXApplicationProject2 extends Application {

    private Scene shome;
    private Stage stage;

    private TableView<Account> table;

    private BankSystem bankSystem = new BankSystem();

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;

        // ==================== Home Page ====================
        Label mainTitle = new Label("Bank System");
        mainTitle.setId("title");

        Button btnShow = new Button("Show All Accounts");
        Button btnDel = new Button("Delete");
        Button btnSearch = new Button("Search");
        Button btnDeposite = new Button("Deposit");
        Button btnInsert = new Button("Insert");
        Button btnWithdraw = new Button("Withdraw");
        Button btnExit = new Button("Exit");
        btnExit.setId("exitbtn");

        btnSearch.setPrefSize(200, 50);
        btnShow.setPrefSize(200, 50);
        btnInsert.setPrefSize(200, 50);
        btnDeposite.setPrefSize(200, 50);
        btnWithdraw.setPrefSize(200, 50);
        btnDel.setPrefSize(200, 50);
        btnExit.setPrefSize(300, 50);

        HBox titlebox = new HBox(mainTitle);
        titlebox.setAlignment(Pos.CENTER);

        VBox left = new VBox(btnShow, btnSearch, btnInsert);
        left.setSpacing(40);
        VBox right = new VBox(btnDeposite, btnWithdraw, btnDel);
        right.setSpacing(40);

        HBox middle = new HBox(left, right);
        middle.setSpacing(40);
        middle.setAlignment(Pos.CENTER);

        HBox bottom = new HBox(btnExit);
        bottom.setAlignment(Pos.CENTER);

        VBox roothome = new VBox(titlebox, middle, bottom);
        roothome.setAlignment(Pos.CENTER);
        roothome.setPadding(new Insets(20));
        roothome.setSpacing(40);

        btnExit.setOnAction(e -> {
            Alert aexit = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to exit?");
            aexit.setHeaderText("Confirm Exit");
            aexit.showAndWait();
            if (aexit.getResult() == ButtonType.OK) {
                System.exit(0);
            }
        });

        btnShow.setOnAction(e -> ShowAllAccounts());
        btnInsert.setOnAction(e -> insertAccount());
        btnDel.setOnAction(e -> deleteAccount());
        btnSearch.setOnAction(e -> searchAccount());
        btnWithdraw.setOnAction(e -> withdrawAccount());
        btnDeposite.setOnAction(e -> depositAccount());

        shome = new Scene(roothome, 600, 600);
        shome.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Home Page");
        stage.setScene(shome);
        stage.show();

        stage.setOnCloseRequest(e -> {
            Alert aexit = new Alert(Alert.AlertType.CONFIRMATION, "Are You Sure You Want To Exit ?");
            aexit.setHeaderText("Confirm Exit");
            aexit.showAndWait();
            if (aexit.getResult().getText().equals("Cancel")) {
                e.consume();
            }
        });
    }

    // ==================== Show All Accounts ====================
    public void ShowAllAccounts() {

        Label titleLabel = new Label("All Accounts");
        titleLabel.setId("title");
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(shome));

        if (table == null) {
            table = new TableView<>();

            TableColumn<Account, String> colId = new TableColumn<>("ID");
            colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));

            TableColumn<Account, String> colName = new TableColumn<>("Name");
            colName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));

            TableColumn<Account, Double> colBalance = new TableColumn<>("Balance");
            colBalance.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getBalance()));

            TableColumn<Account, String> colType = new TableColumn<>("Type");
            colType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getType()));

            table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
            table.setMaxWidth(Double.MAX_VALUE);
            VBox.setVgrow(table, Priority.ALWAYS);
            table.getColumns().addAll(colId, colName, colBalance, colType);
        }

        table.setItems(bankSystem.getAllAccounts());

        VBox root = new VBox(titleLabel, table, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setSpacing(40);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Show All Accounts");
        stage.setScene(scene);
        stage.show();
    }

    // ==================== Insert Account ====================
    public void insertAccount() {

        Label titleLabel = new Label("Insert New Account");
        titleLabel.setId("title");

        Label addid = new Label("ID :");
        Label addname = new Label("Name :");
        Label addbalance = new Label("Balance :");

        TextField addidf = new TextField();
        TextField addnamef = new TextField();
        TextField addbalancef = new TextField();

        addidf.setPromptText("Enter Account ID");
        addnamef.setPromptText("Enter Account Name");
        addbalancef.setPromptText("Enter Initial Balance");

        ToggleGroup group = new ToggleGroup();
        RadioButton rb1 = new RadioButton("Saving Account");
        RadioButton rb2 = new RadioButton("Current Account");
        rb1.setToggleGroup(group);
        rb2.setToggleGroup(group);

        Button addbtn = new Button("Insert");
        addbtn.setId("ok-btn");
        Button backBtn = new Button("Back");

        addbtn.setOnAction(e -> {

            if (!Validation.isValidId(addidf.getText())) {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid ID").show();
                return;
            }
            if (!Validation.isValidName(addnamef.getText())) {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid Name").show();
                return;
            }
            if (!Validation.isValidBalance(addbalancef.getText())) {
                new Alert(Alert.AlertType.ERROR, "Balance must be a number >= 0").show();
                return;
            }
            if (group.getSelectedToggle() == null) {
                new Alert(Alert.AlertType.WARNING, "Please select account type").show();
                return;
            }

            RadioButton selected = (RadioButton) group.getSelectedToggle();
            Account account;

            if (selected == rb1) {
                account = new SavingAccount(
                        addidf.getText().trim(),
                        addnamef.getText().trim(),
                        Double.parseDouble(addbalancef.getText())
                );
            } else {
                account = new CurrentAccount(
                        addidf.getText().trim(),
                        addnamef.getText().trim(),
                        Double.parseDouble(addbalancef.getText())
                );
            }

            bankSystem.insertAccount(account);

            addidf.clear();
            addnamef.clear();
            addbalancef.clear();
            group.selectToggle(null);
        });

        backBtn.setOnAction(e -> stage.setScene(shome));

        GridPane gadd = new GridPane();
        gadd.add(addid, 0, 0);
        gadd.add(addidf, 1, 0);
        gadd.add(addname, 0, 1);
        gadd.add(addnamef, 1, 1);
        gadd.add(addbalance, 0, 2);
        gadd.add(addbalancef, 1, 2);
        gadd.add(rb1, 0, 3);
        gadd.add(rb2, 1, 3);
        gadd.add(addbtn, 0, 4, 2, 1);
        gadd.setPadding(new Insets(20));
        gadd.setAlignment(Pos.CENTER);
        gadd.setVgap(20);
        gadd.setHgap(10);

        VBox root = new VBox(titleLabel, gadd, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);

        Scene scene = new Scene(root, 500, 500);
        scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Insert Page");
        stage.setScene(scene);
        stage.show();
    }

    // ==================== Delete Account ====================
    public void deleteAccount() {

        Label title = new Label("Delete Account");
        title.setId("title");
        Label idLabel = new Label("Enter ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter Account ID");

        Button deleteBtn = new Button("Delete");
        deleteBtn.setId("exitbtn");
        Button backBtn = new Button("Back");

        deleteBtn.setOnAction(e -> {

            if (!Validation.isValidId(idField.getText())) {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid ID").show();
                return;
            }
            bankSystem.DeleteAccount(idField.getText().trim());
            idField.clear();
        });

        backBtn.setOnAction(e -> stage.setScene(shome));

        GridPane grid = new GridPane();
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(deleteBtn, 0, 1, 2, 1);
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(20);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);

        Scene scene = new Scene(root, 500, 400);
        scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Delete Page");
        stage.setScene(scene);
        stage.show();
    }

    // ==================== Search Account ====================
    public void searchAccount() {

        Label title = new Label("Search Account");
        title.setId("title");
        Label idLabel = new Label("Enter ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter Account ID");

        Button searchBtn = new Button("Search");
        Button backBtn = new Button("Back");

        TableView<Account> searchTable = new TableView<>();

        TableColumn<Account, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));

        TableColumn<Account, String> colName = new TableColumn<>("Name");
        colName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));

        TableColumn<Account, Double> colBalance = new TableColumn<>("Balance");
        colBalance.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getBalance()));

        TableColumn<Account, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getType()));

        searchTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        searchTable.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(searchTable, Priority.ALWAYS);
        searchTable.getColumns().addAll(colId, colName, colBalance, colType);

        searchBtn.setOnAction(e -> {
            //  Validation
            if (!Validation.isValidId(idField.getText())) {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid ID").show();
                return;
            }
            Account acc = bankSystem.searchAccount(idField.getText().trim());
            if (acc != null) {
                searchTable.setItems(FXCollections.observableArrayList(acc));
            }
        });

        backBtn.setOnAction(e -> stage.setScene(shome));

        GridPane grid = new GridPane();
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(searchBtn, 0, 1, 2, 1);
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, searchTable, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 700, 500);
        scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Search Page");
        stage.setScene(scene);
        stage.show();
    }

    // ==================== Withdraw ====================
    public void withdrawAccount() {

        Label title = new Label("Withdraw");
        title.setId("title");
        Label idLabel = new Label("Enter ID:");
        Label amountLabel = new Label("Enter Amount:");

        TextField idField = new TextField();
        TextField amountField = new TextField();
        idField.setPromptText("Enter Account ID");
        amountField.setPromptText("Enter Amount");

        Button withdrawBtn = new Button("Withdraw");
        withdrawBtn.setId("exitbtn");
        Button backBtn = new Button("Back");

        withdrawBtn.setOnAction(e -> {
            if (!Validation.isValidFields(idField.getText(), amountField.getText())) {
                new Alert(Alert.AlertType.ERROR, "Please fill all fields correctly").show();
                return;
            }

            Account acc = bankSystem.searchAccount(idField.getText().trim());
            if (acc == null) {
                return;
            }

            BankOperations op;
            if (acc.getType().equalsIgnoreCase("Saving")) {
                op = new SavingAccount();
            } else if (acc.getType().equalsIgnoreCase("Current")) {
                op = new CurrentAccount();
            } else {
                new Alert(Alert.AlertType.ERROR, "Unknown account type: " + acc.getType()).show();
                return;
            }

            op.withdraw(idField.getText().trim(), amountField.getText().trim());
            amountField.clear();
        });

        backBtn.setOnAction(e -> stage.setScene(shome));

        GridPane grid = new GridPane();
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(amountLabel, 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(withdrawBtn, 0, 2, 2, 1);
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);

        Scene scene = new Scene(root, 500, 400);
        scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Withdraw Page");
        stage.setScene(scene);
        stage.show();
    }

    // ==================== Deposit ====================
    public void depositAccount() {

        Label title = new Label("Deposit");
        title.setId("title");
        Label idLabel = new Label("Enter ID:");
        Label amountLabel = new Label("Enter Amount:");

        TextField idField = new TextField();
        TextField amountField = new TextField();
        idField.setPromptText("Enter Account ID");
        amountField.setPromptText("Enter Amount");

        Button depositBtn = new Button("Deposit");
        depositBtn.setId("ok-btn");
        Button backBtn = new Button("Back");

        depositBtn.setOnAction(e -> {
            if (!Validation.isValidFields(idField.getText(), amountField.getText())) {
                new Alert(Alert.AlertType.ERROR, "Please fill all fields correctly").show();
                return;
            }

            Account acc = bankSystem.searchAccount(idField.getText().trim());
            if (acc == null) {
                return;
            }

            BankOperations op;
            if (acc.getType().equalsIgnoreCase("Saving")) {
                op = new SavingAccount();
            } else if (acc.getType().equalsIgnoreCase("Current")) {
                op = new CurrentAccount();
            } else {
                new Alert(Alert.AlertType.ERROR, "Unknown account type: " + acc.getType()).show();
                return;
            }

            op.deposit(idField.getText().trim(), amountField.getText().trim());
            amountField.clear();
        });

        backBtn.setOnAction(e -> stage.setScene(shome));

        GridPane grid = new GridPane();
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(amountLabel, 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(depositBtn, 0, 2, 2, 1); 
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);

        Scene scene = new Scene(root, 500, 400);
        scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());

        stage.setTitle("Deposit Page");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
