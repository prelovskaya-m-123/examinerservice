package pro.skyjava.course2.examinerservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.QuestionService;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExaminerServiceImplTest {

    private QuestionService mockQuestionService;
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        mockQuestionService = Mockito.mock(QuestionService.class);
        examinerService = new ExaminerServiceImpl(mockQuestionService);
    }

    // 1. amount <= 0 → BAD_REQUEST
    @Test
    void getQuestions_AmountZero_ShouldThrowBadRequest() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(0)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("положительным числом"));
    }

    @Test
    void getQuestions_AmountNegative_ShouldThrowBadRequest() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(-5)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("положительным числом"));
    }

    // 2. amount > totalQuestions → BAD_REQUEST
    @Test
    void getQuestions_AmountGreaterThanAvailable_ShouldThrowBadRequest() {
        when(mockQuestionService.getAll()).thenReturn(
                Set.of(
                        new Question("Q1", "A1"),
                        new Question("Q2", "A2")
                )
        );

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(5)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("Невозможно выдать 5 вопросов: доступно только 2"));
    }

    // 3. Успешный случай: amount <= totalQuestions
    @Test
    void getQuestions_ValidAmount_ShouldReturnQuestions() {
        Set<Question> questions = Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3")
        );
        when(mockQuestionService.getAll()).thenReturn(questions);

        List<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        assertTrue(questions.containsAll(result));
    }

    // 4. Краевой случай: amount == totalQuestions
    @Test
    void getQuestions_AmountEqualsTotal_ShouldReturnAllQuestions() {
        Set<Question> questions = Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2")
        );
        when(mockQuestionService.getAll()).thenReturn(questions);

        List<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        assertEquals(new HashSet<>(result), questions);
    }
}