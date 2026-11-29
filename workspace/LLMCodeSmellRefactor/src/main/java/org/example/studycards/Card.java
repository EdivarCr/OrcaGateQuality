package org.example.studycards;

import java.util.Objects;

public class Card {
    private String question;
    private String answer;

    public Card(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void edit(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public boolean checkAnswer(String candidateAnswer) {
        if (this.answer == null || candidateAnswer == null) {
            return Objects.equals(this.answer, candidateAnswer);
        }
        return this.answer.trim().equalsIgnoreCase(candidateAnswer.trim());
    }

    public boolean hasValidContent() {
        return isNonBlank(this.question) && isNonBlank(this.answer);
    }

    public String toFormattedDisplay() {
        String formattedQuestion = this.question != null ? this.question : "";
        String formattedAnswer = this.answer != null ? this.answer : "";
        return "Q: " + formattedQuestion + " | A: " + formattedAnswer;
    }

    private boolean isNonBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Card)) {
            return false;
        }
        Card card = (Card) o;
        return Objects.equals(question, card.question)
                && Objects.equals(answer, card.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }

    @Override
    public String toString() {
        return "Card{question='" + question + "', answer='" + answer + "'}";
    }
}