package ru.otus.spring.service;

import ru.otus.spring.domain.Question;

import java.util.List;

public class PrintServiceImpl implements PrintService {

    @Override
    public void printQuestion(Question question) {
        System.out.println(question.getText());
        List<String> answers = question.getAnswers();
        for (int i = 0; i < answers.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + answers.get(i));
        }
        System.out.println();
    }
}
