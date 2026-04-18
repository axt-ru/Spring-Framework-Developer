package ru.otus.spring.service;

import ru.otus.spring.dao.QuestionDao;
import ru.otus.spring.domain.Question;

import java.util.List;

public class TestingServiceImpl implements TestingService {

    private final QuestionDao questionDao;

    private final PrintService printService;

    public TestingServiceImpl(QuestionDao questionDao, PrintService printService) {
        this.questionDao = questionDao;
        this.printService = printService;
    }

    @Override
    public void run() {
        List<Question> questions = questionDao.findAll();
        for (Question question : questions) {
            printService.printQuestion(question);
        }
    }
}
