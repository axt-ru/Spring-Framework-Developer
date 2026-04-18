package ru.otus.spring.dao;

import ru.otus.spring.domain.Question;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class QuestionDaoCsv implements QuestionDao {

    private final String resourceName;

    public QuestionDaoCsv(String resourceName) {
        this.resourceName = resourceName;
    }

    @Override
    public List<Question> findAll() {
        List<Question> questions = new ArrayList<>();
        try (InputStream is = getClass().getResourceAsStream(resourceName);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                questions.add(parseLine(line));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read questions from resource: " + resourceName, e);
        }
        return questions;
    }

    private Question parseLine(String line) {
        String[] parts = line.split(";");
        String text = parts[0].trim();
        List<String> answers = new ArrayList<>();
        for (int i = 1; i < parts.length; i++) {
            String answer = parts[i].trim();
            if (!answer.isEmpty()) {
                answers.add(answer);
            }
        }
        return new Question(text, answers);
    }
}
