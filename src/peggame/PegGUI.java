package peggame;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class PegGUI extends Application {
    private squareGame peggame;
    private GridPane board;
    private Label status;

    private Circle selectedPeg = null;
    private int selectedRow = -1;
    private int selectedCol = -1;

    @Override
    public void start(Stage primaryStage) throws Exception {

        initializeGame(primaryStage);

        updateStatus();

        setupBoard();

        createScene(primaryStage);
    }

    private void initializeGame(Stage primaryStage) throws Exception {
        FileChooser fileChooser = new FileChooser();
        File currentDirectory = new File(System.getProperty("user.dir"));
        if (currentDirectory.isDirectory()) {
            fileChooser.setInitialDirectory(currentDirectory);
        }
        File file = fileChooser.showOpenDialog(primaryStage);

        if (file != null) {
            try {
                peggame = (squareGame) fileReader.reader(file.getPath());
            } catch (IOException e) {
                showErrorDialog("Could not load file.");
            }
        }
    }

    private void updateStatus() {
        if (status == null) {
            status = new Label();
        }
        status.setText("Game Status: " + peggame.getgGamestate());
    }

    private void setupBoard() {
        board = new GridPane();

        for (int row = 0; row < peggame.board.length; row++) {
            for (int col = 0; col < peggame.board[row].length; col++) {
                Group circle = createPeg(row, col);
                board.add(circle, col, row);
            }
        }
    }

    private Group createPeg(int row, int col) {
        double pegSize = 50.0;

        Rectangle backgroundRect = new Rectangle(pegSize, pegSize, Color.RED);
        backgroundRect.setStroke(Color.BLACK);

        Circle innerCircle = new Circle(15);
        innerCircle.setFill(peggame.board[row][col] == 1 ? Color.BLACK : Color.WHITE);
        innerCircle.setStroke(Color.BLACK);

        // Set the position of the shapes
        double xPos = 25 + col * pegSize;
        double yPos = 25 + row * pegSize;

        backgroundRect.setX(xPos);
        backgroundRect.setY(yPos);

        innerCircle.setCenterX(xPos + pegSize / 2.0);
        innerCircle.setCenterY(yPos + pegSize / 2.0);

        // Add mouse click event handler directly to the inner circle
        innerCircle.setOnMouseClicked(event -> handleMouseClick(row, col));

        Group group = new Group();
        group.getChildren().addAll(backgroundRect, innerCircle);

        return group;
    }

    private void createScene(Stage primaryStage) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f0f0f0;");

        Button loadButton = new Button("Load Game");
        loadButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        loadButton.setOnAction(event -> loadGame());

        Button saveButton = new Button("Save Game");
        saveButton.setStyle("-fx-background-color: #008CBA; -fx-text-fill: white;");
        saveButton.setOnAction(event -> saveGame());

        Button closeButton = new Button("Close");
        closeButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        closeButton.setOnAction(event -> closeGame(primaryStage));

        HBox gameStateBox = new HBox(status);
        gameStateBox.setSpacing(10);
        gameStateBox.setPadding(new Insets(10));

        HBox buttonBox = new HBox(loadButton, saveButton, closeButton);
        buttonBox.setSpacing(30);
        buttonBox.setPadding(new Insets(10));

        BorderPane.setAlignment(board, javafx.geometry.Pos.CENTER);

        root.setCenter(board);
        root.setTop(gameStateBox);
        root.setBottom(buttonBox);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();

        board.prefWidthProperty().bind(scene.widthProperty());
        board.prefHeightProperty().bind(scene.heightProperty());
    }

    private void closeGame(Stage primaryStage) {
        primaryStage.close();
    }

    private void loadGame() {
        File file = new File("peggame.txt");
    if (file != null && file.exists()) {
        try (Scanner scanner = new Scanner(file)) {
            int size = scanner.nextInt();
            scanner.nextLine();

            peggame.board = new int[size][size];

            for (int row = 0; row < size; row++) {
                String line = scanner.nextLine();
                for (int col = 0; col < size; col++) {
                    peggame.board[row][col] = line.charAt(col) == 'o' ? 1 : 0;
                }
            }
            updateBoard();
        } catch (FileNotFoundException e) {
            showErrorDialog("Could not load game from file.");
        }
    }
}


    private void saveGame() {
        File file = new File("peggame.txt");
        peggame.getgGamestate();
       
        if (file != null) {
            try (PrintWriter writer = new PrintWriter(file)) {
                writer.println(peggame.board.length);

                for (int row = 0; row < peggame.board.length; row++) {
                    for (int col = 0; col < peggame.board[row].length; col++) {
                        if (peggame.board[row][col] == 1) {
                            writer.print("o");
                        } else {
                            writer.print(".");
                        }
                    }
                    writer.println();
                    updateStatus();
                }
            } catch (FileNotFoundException e) {
                showErrorDialog("Game Save Failed.");
            }
        }
    }

    private void showErrorDialog(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void handleMouseClick(int row, int col) {
        Group clickedPegGroup = (Group) getNode(row, col, board);

        // Find the inner circle within the clicked Group
        Circle clickedPeg = (Circle) clickedPegGroup.getChildren().get(1);

        if (selectedPeg != null && selectedRow == row && selectedCol == col) {
            // Deselect the peg
            selectedPeg.setFill(peggame.board[row][col] == 1 ? Color.BLACK : Color.WHITE);
            selectedPeg.setStroke(Color.BLACK);
            selectedPeg = null;
            selectedRow = -1;
            selectedCol = -1;
        } else {
            if (peggame.board[row][col] == 1) {
                if (selectedPeg != null) {
                    // Deselect the previously selected peg
                    selectedPeg.setFill(peggame.board[selectedRow][selectedCol] == 1 ? Color.BLACK : Color.WHITE);
                    selectedPeg.setStroke(Color.BLACK);
                }
                // Select the new peg
                selectedPeg = clickedPeg;
                selectedRow = row;
                selectedCol = col;
                selectedPeg.setFill(Color.DARKRED);
                selectedPeg.setStroke(Color.BLACK);
            } else if (selectedPeg != null) {
                // Try to make a move
                try {
                    peggame.makeMove(new Move(new Location(selectedRow, selectedCol), new Location(row, col)));
                    updateBoard();
                } catch (PegGameException e) {
                    showErrorDialog(e.getMessage());
                }
                // Deselect the peg after the move
                selectedPeg.setFill(peggame.board[selectedRow][selectedCol] == 1 ? Color.BLACK : Color.WHITE);
                selectedPeg.setStroke(Color.BLACK);
                selectedPeg = null;
                selectedRow = -1;
                selectedCol = -1;
            }
        }
    }

    private void updateBoard() {
        int numRows = peggame.board.length;
        int numCols = peggame.board[0].length;

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                Group pegGroup = (Group) getNode(row, col, board);
                Circle innerCircle = (Circle) pegGroup.getChildren().get(1);

                if (peggame.board[row][col] == 1) {
                    innerCircle.setFill(Color.BLACK);
                } else {
                    innerCircle.setFill(Color.WHITE);
                }

            }
        }
    }

    private Node getNode(final int row, final int column, GridPane gridPane) {
        ObservableList<Node> children = gridPane.getChildren();

        for (Node node : children) {
            Integer rowIndex = GridPane.getRowIndex(node);
            Integer colIndex = GridPane.getColumnIndex(node);

            if (rowIndex != null && colIndex != null && rowIndex == row && colIndex == column) {
                return node;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
