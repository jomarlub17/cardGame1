package com.cardgames.cardgame;

import javafx.application.Application;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import java.util.ArrayList;
import java.util.List;

public class toTwenty4 extends Application {

    private DeckOfCards deck = new DeckOfCards();
    private Card[] hand = new Card[4];
    private CardPane[] cardPanes = new CardPane[4];
    private TextField solutionField;
    private TextField expressionField;

    @Override
    public void start(Stage primaryStage) {

        // Deal the first hand
        Card[] initial = deck.dealFour();
        for (int i = 0; i < 4; i++) {
            hand[i] = initial[i];
            cardPanes[i] = new CardPane(hand[i]);
        }

        // Top bar
        Button solveButton = new Button("Find a Solution");
        solutionField = new TextField();
        solutionField.setEditable(false);
        solutionField.setPrefWidth(160);
        Button refreshButton = new Button("Refresh");

        HBox topBar = new HBox(10, solveButton, solutionField, refreshButton);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(8));

        // Cards row
        HBox cardsBox = new HBox(12);
        cardsBox.setAlignment(Pos.CENTER);
        cardsBox.setPadding(new Insets(10));
        cardsBox.getChildren().addAll(cardPanes);

        // Bottom bar
        Label enterLabel = new Label("Enter an expression:");
        expressionField = new TextField();
        expressionField.setPrefWidth(160);
        Button verifyBtn = new Button("Verify");

        HBox bottomBar = new HBox(10, enterLabel, expressionField, verifyBtn);
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setPadding(new Insets(8));

        // Stack everything vertically
        VBox root = new VBox(10, topBar, cardsBox, bottomBar);
        root.setAlignment(Pos.CENTER);

        // Button actions
        refreshButton.setOnAction(e -> refreshCards());
        solveButton.setOnAction(e -> findSolution());
        verifyBtn.setOnAction(e -> verifyExpression());

        // Show the window
        Scene scene = new Scene(root);
        primaryStage.setTitle("24 Card Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private void refreshCards() {
        Card[] newHand = deck.dealFour();
        for (int i = 0; i < 4; i++) {
            hand[i] = newHand[i];
            cardPanes[i].setCard(hand[i]);
        }
        solutionField.clear();
        expressionField.clear();
    }

    private void findSolution() {
        int[] values = new int[4];
        for (int i = 0; i < 4; i++) values[i] = hand[i].getValue();

        String solution = solve(values);
        if (solution != null) {
            solutionField.setText(solution);
        } else {
            solutionField.setText("No solution exists");
        }
    }

    private String solve(int[] values) {
        char[] ops = {'+', '-', '*', '/'};
        List<int[]> perms = new ArrayList<>();
        permute(values.clone(), 0, perms);

        for (int[] p : perms) {
            int a = p[0], b = p[1], c = p[2], d = p[3];
            for (char op1 : ops) {
                for (char op2 : ops) {
                    for (char op3 : ops) {
                        String[] exprs = {
                                String.format("((%d%c%d)%c%d)%c%d", a,op1,b,op2,c,op3,d),
                                String.format("(%d%c(%d%c%d))%c%d", a,op1,b,op2,c,op3,d),
                                String.format("(%d%c%d)%c(%d%c%d)", a,op1,b,op2,c,op3,d),
                                String.format("%d%c((%d%c%d)%c%d)", a,op1,b,op2,c,op3,d),
                                String.format("%d%c(%d%c(%d%c%d))", a,op1,b,op2,c,op3,d),
                        };
                        for (String expr : exprs) {
                            try {
                                double result = gameLogic.eval(expr);
                                if (Math.abs(result - 24.0) < 1e-9) return expr;
                            } catch (Exception ignored) {}
                        }
                    }
                }
            }
        }
        return null;
    }

    private void permute(int[] arr, int start, List<int[]> result) {
        if (start == arr.length) {
            result.add(arr.clone());
            return;
        }
        for (int i = start; i < arr.length; i++) {
            int tmp = arr[start]; arr[start] = arr[i]; arr[i] = tmp;
            permute(arr, start + 1, result);
            tmp = arr[start]; arr[start] = arr[i]; arr[i] = tmp;
        }
    }

    private void verifyExpression() {
        String expr = expressionField.getText().trim();
        if (expr.isEmpty()) {
            showAlert("Empty", "Please enter an expression!");
            return;
        }

        // extract numbers from the expression
        List<Integer> usedNums = new ArrayList<>();
        int i = 0;
        while (i < expr.length()) {
            if (Character.isDigit(expr.charAt(i))) {
                int start = i;
                while (i < expr.length() && Character.isDigit(expr.charAt(i))) i++;
                usedNums.add(Integer.parseInt(expr.substring(start, i)));
            } else {
                i++;
            }
        }

        // get card values
        int[] cardValues = new int[4];
        for (int j = 0; j < 4; j++) cardValues[j] = hand[j].getValue();

        // sort both and compare
        int[] usedArr = usedNums.stream().mapToInt(Integer::intValue).sorted().toArray();
        java.util.Arrays.sort(cardValues);

        if (!java.util.Arrays.equals(usedArr, cardValues)) {
            showAlert("Wrong Numbers", "Your numbers don't match the cards!");
            return;
        }

        // evaluate
        try {
            double result = gameLogic.eval(expr);
            if (Math.abs(result - 24.0) < 1e-9) {
                showAlert("Correct!", expr + " = 24. Well done!");
            } else {
                showAlert("Wrong", expr + " = " + result + ", not 24!");
            }
        } catch (Exception ex) {
            showAlert("Invalid", "Could not evaluate: " + ex.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public static void main(String[] args) {
        launch(args);
    }
}