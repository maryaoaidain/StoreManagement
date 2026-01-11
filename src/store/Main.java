package store;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    Store store = new Store();

    @Override
    public void start(Stage stage) {

        TextField nameField = new TextField();
        TextField priceField = new TextField();
        TextField quantityField = new TextField();

        nameField.setPromptText("Product Name");
        priceField.setPromptText("Price");
        quantityField.setPromptText("Quantity");

        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button searchBtn = new Button("Search");
        Button showBtn = new Button("Show All");

        TextArea output = new TextArea();
        output.setEditable(false);

        addBtn.setOnAction(e -> {
            store.add(
                    nameField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(quantityField.getText())
            );
            output.setText("Product Added");
            nameField.clear();
            priceField.clear();
            quantityField.clear();
        });

        deleteBtn.setOnAction(e -> {
            store.delete(nameField.getText());
            output.setText("Product Deleted");
            nameField.clear();
        });

        searchBtn.setOnAction(e -> {
            Product p = store.search(nameField.getText());
            if (p != null) {
                output.setText(
                        "Name: " + p.name +
                                "\nPrice: " + p.price +
                                "\nQuantity: " + p.quantity
                );
            } else {
                output.setText("Product Not Found");
            }
        });

        showBtn.setOnAction(e -> output.setText(store.list()));

        VBox inputs = new VBox(10, nameField, priceField, quantityField);
        HBox buttons = new HBox(10, addBtn, deleteBtn, searchBtn, showBtn);

        VBox root = new VBox(15, inputs, buttons, output);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 450, 400);
        stage.setTitle("Store Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
