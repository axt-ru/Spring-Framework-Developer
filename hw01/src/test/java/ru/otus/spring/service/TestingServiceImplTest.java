package ru.otus.spring.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.spring.dao.QuestionDao;
import ru.otus.spring.domain.Question;

import java.util.List;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TestingServiceImplTest {

    @Mock
    private QuestionDao questionDao;

    @Mock
    private PrintService printService;

    @InjectMocks
    private TestingServiceImpl testingService;

    @Test
    void runShouldPrintAllQuestions() {
        Question q1 = new Question("What is 2+2?", List.of("3", "4", "5"));
        Question q2 = new Question("Capital of France?", List.of("Paris", "London"));
        when(questionDao.findAll()).thenReturn(List.of(q1, q2));

        testingService.run();

        verify(questionDao, times(1)).findAll();
        verify(printService, times(1)).printQuestion(q1);
        verify(printService, times(1)).printQuestion(q2);
    }

    @Test
    void runShouldHandleEmptyQuestionList() {
        when(questionDao.findAll()).thenReturn(List.of());

        testingService.run();

        verify(questionDao, times(1)).findAll();
    }
}
