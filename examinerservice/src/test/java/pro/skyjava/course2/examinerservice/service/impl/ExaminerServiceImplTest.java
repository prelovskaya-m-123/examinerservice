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
    void getQuestions_NonPositiveAmount_ShouldThrowBadRequest() {
        assertAll(
                () -> assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(0)),
                () -> assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(-5))
        );

        verify(mockQuestionService, never()).getAll();
    }

    // 2. amount > totalQuestions или пустое хранилище → BAD_REQUEST
    @Test
    void getQuestions_InsufficientQuestions_ShouldThrowBadRequest() {
        // Пустое хранилище
        when(mockQuestionService.getAll()).thenReturn(Set.of());
        ResponseStatusException e1 = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(1)
        );
        assertEquals(HttpStatus.BAD_REQUEST, e1.getStatusCode());


        // amount > total
        Set<Question> questions = Set.of(new Question("Q1", "A1"));
        when(mockQuestionService.getAll()).thenReturn(questions);
        ResponseStatusException e2 = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(5)
        );
        assertEquals(HttpStatus.BAD_REQUEST, e2.getStatusCode());
    }

    // 3. getAll() возвращает null → BAD_REQUEST
    @Test
    void getQuestions_NullFromService_ShouldThrowBadRequest() {
        when(mockQuestionService.getAll()).thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(1)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertEquals("Не удалось получить вопросы из сервиса", exception.getMessage());
    }

    // 4. Успешный случай: amount <= totalQuestions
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

    // 5. Краевой случай: amount == totalQuestions
    @Test
    void getQuestions_AmountEqualsTotal_ShouldReturnAllQuestions() {
        Set<Question> questions = Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2")
        );
        when(mockQuestionService.getAll()).thenReturn(questions);

        List<Question> result = examinerService.getQuestions(2);

        assertEquals(questions.size(), result.size());
        assertEquals(new HashSet<>(result), questions);
    }
}
