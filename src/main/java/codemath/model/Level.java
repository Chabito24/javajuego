package codemath.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un nivel de CodeMath Adventure.
 * Cada nivel contiene un número identificador, un puntaje requerido
 * y una colección de preguntas.
 */
public class Level {

    private int number;
    private int requiredScore;
    private List<Question> questions;

    /**
     * Crea un nivel con número y puntaje requerido.
     *
     * @param number número del nivel
     * @param requiredScore puntaje esperado del nivel
     */
    public Level(int number, int requiredScore) {
        this.number = number;
        this.requiredScore = requiredScore;
        this.questions = new ArrayList<>();
    }

    /**
     * Agrega una pregunta al nivel si la pregunta no es nula.
     *
     * @param question pregunta que será agregada al nivel
     */
    public void addQuestion(Question question) {
        if (question != null) {
            questions.add(question);
        }
    }

    public int getNumber() {
        return number;
    }

    public int getRequiredScore() {
        return requiredScore;
    }

    public List<Question> getQuestions() {
        return questions;
    }
}