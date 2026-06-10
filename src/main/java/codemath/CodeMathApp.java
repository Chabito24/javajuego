package codemath;

import codemath.model.Game;
import codemath.model.Question;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Interfaz grafica principal de CodeMath Adventure usando JavaFX.
 */
public class CodeMathApp extends Application {

    private Game game;

    private Label titleLabel;
    private Label levelLabel;
    private Label livesLabel;
    private Label scoreLabel;
    private Label questionLabel;
    private TextField answerField;
    private Button answerButton;
    private Label messageLabel;

    @Override
    public void start(Stage primaryStage) {
        game = new Game("Jugador");

        titleLabel = new Label("CodeMath Adventure");
        levelLabel = new Label();
        livesLabel = new Label();
        scoreLabel = new Label();
        questionLabel = new Label();
        answerField = new TextField();
        answerButton = new Button("Responder");
        messageLabel = new Label();

        answerField.setPromptText("Escribe tu respuesta");

        answerButton.setOnAction(event -> validateAnswer());

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(
                titleLabel,
                levelLabel,
                livesLabel,
                scoreLabel,
                questionLabel,
                answerField,
                answerButton,
                messageLabel
        );

        updateScreen();

        Scene scene = new Scene(root, 500, 350);

        primaryStage.setTitle("CodeMath Adventure");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Valida la respuesta escrita por el jugador y actualiza la interfaz.
     */
    private void validateAnswer() {
        String userAnswer = answerField.getText();

        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            messageLabel.setText("Debes escribir una respuesta.");
            return;
        }

        boolean isCorrect = game.answerCurrentQuestion(userAnswer);

        if (isCorrect) {
            messageLabel.setText("Respuesta correcta.");
        } else {
            messageLabel.setText("Respuesta incorrecta. Pierdes una vida.");
        }

        answerField.clear();
        updateScreen();
    }

    /**
     * Actualiza los textos visibles segun el estado actual del juego.
     */
    private void updateScreen() {
        levelLabel.setText("Nivel: " + game.getCurrentLevelNumber());
        livesLabel.setText("Vidas: " + game.getPlayer().getLives());
        scoreLabel.setText("Puntaje: " + game.getPlayer().getScore());

        if (game.isGameCompleted()) {
            questionLabel.setText("Felicitaciones. Completaste todos los niveles.");
            answerField.setDisable(true);
            answerButton.setDisable(true);
            return;
        }

        if (game.isGameOver()) {
            questionLabel.setText("Juego terminado. Te quedaste sin vidas.");
            answerField.setDisable(true);
            answerButton.setDisable(true);
            return;
        }

        Question currentQuestion = game.getCurrentQuestion();
        questionLabel.setText(currentQuestion.getStatement());
    }

    public static void main(String[] args) {
        launch(args);
    }
}