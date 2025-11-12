package pro.skyjava.course2.examinerservice.service.impl;

import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.QuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private QuestionService questionService;

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
    }

    // TESTS FOR add(String, String)

    // Добавление вопроса: корректный ввод — должен добавить вопрос
    @Test
    void addQuestion_ValidInput_ShouldAddQuestion() {
        Question question = questionService.add("Вопрос?", "Ответ");

        assertNotNull(question);
        assertEquals("Вопрос?", question.getQuestion());
        assertEquals("Ответ", question.getAnswer());
    }

    // Добавление вопроса: null‑вопрос — должно выбросить исключение
    @Test
    void addQuestion_NullQuestion_ShouldThrowException() {
        Executable executable = () -> questionService.add(null, "Ответ");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Текст вопроса не может быть null или пустым"));
    }

    // Добавление вопроса: пустой вопрос — должно выбросить исключение
    @Test
    void addQuestion_EmptyQuestion_ShouldThrowException() {
        Executable executable = () -> questionService.add("   ", "Ответ");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Текст вопроса не может быть null или пустым"));
    }

    // Добавление вопроса: null‑ответ — должно выбросить исключение
    @Test
    void addQuestion_NullAnswer_ShouldThrowException() {
        Executable executable = () -> questionService.add("Вопрос?", null);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Текст ответа не может быть null или пустым"));
    }

    // Добавление вопроса: пустой ответ — должно выбросить исключение
    @Test
    void addQuestion_EmptyAnswer_ShouldThrowException() {
        Executable executable = () -> questionService.add("Вопрос?", "   ");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Текст ответа не может быть null или пустым"));
    }

    // TESTS FOR add(Question)

    // Добавление объекта вопроса: корректный ввод — должен добавить
    @Test
    void addQuestionObject_ValidInput_ShouldAdd() {
        Question input = new Question("Q", "A");
        Question result = questionService.add(input);

        assertEquals(input, result);
        assertTrue(questionService.getAll().contains(input));
    }

    // Добавление объекта вопроса: null‑вход — должно выбросить исключение
    @Test
    void addQuestionObject_NullInput_ShouldThrow() {
        Executable executable = () -> questionService.add(null);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Объект Question не может быть null"));
    }

    // Добавление объекта вопроса: пустое поле вопроса — должно выбросить исключение
    @Test
    void addQuestionObject_EmptyQuestionField_ShouldThrow() {
        Question q = new Question("", "A");
        Executable executable = () -> questionService.add(q);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Вопрос не может быть пустым"));
    }

    // Добавление объекта вопроса: пустое поле ответа — должно выбросить исключение
    @Test
    void addQuestionObject_EmptyAnswerField_ShouldThrow() {
        Question q = new Question("Q", "");
        Executable executable = () -> questionService.add(q);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Ответ не может быть пустым"));
    }

    // TESTS FOR remove()

    // Удаление вопроса: существующий вопрос — должен вернуть вопрос
    @Test
    void removeQuestion_Existing_ShouldReturnQuestion() {
        Question q = questionService.add("Q", "A");
        Question removed = questionService.remove(q);

        assertEquals(q, removed);
        assertFalse(questionService.getAll().contains(q));
    }

    // Удаление вопроса: null — должно выбросить исключение
    @Test
    void removeQuestion_Null_ShouldThrow() {
        Executable executable = () -> questionService.remove(null);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, executable);
        assertTrue(exception.getMessage().contains("Объект Question не может быть null"));
    }

    // Удаление вопроса: несуществующий вопрос — должен вернуть null
    @Test
    void removeQuestion_NotExisting_ShouldReturnNull() {
        Question q = new Question("X", "Y");
        Question result = questionService.remove(q);
        assertNull(result);
    }

    // TESTS FOR getAll()

    // Получение всех: после добавления — должны содержать вопросы
    @Test
    void getAll_AfterAdd_ShouldContainQuestions() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");

        Collection<Question> all = questionService.getAll();
        assertEquals(2, all.size());
        assertTrue(all.stream().anyMatch(q -> q.getQuestion().equals("Q1")));
        assertTrue(all.stream().anyMatch(q -> q.getQuestion().equals("Q2")));
    }

    // Получение всех: неизменяемая коллекция
    @Test
    void getAll_UnmodifiableCollection() {
        Collection<Question> all = questionService.getAll();
        Executable addExec = () -> all.add(new Question("X", "Y"));
        assertThrows(UnsupportedOperationException.class, addExec);
    }

    // TESTS FOR getRandomQuestion() / getRandomQuestions()

    // Случайный вопрос: пустое хранилище — должен вернуть null
    @Test
    void getRandomQuestion_EmptyStore_ShouldReturnNull() {
        Question random = questionService.getRandomQuestion();
        assertNull(random);
    }

    // Случайные вопросы: количество 0 — должен вернуть пустой список
    @Test
    void getRandomQuestions_ZeroAmount_ShouldReturnEmptyList() {
        List<Question> result = questionService.getRandomQuestions(0);
        assertTrue(result.isEmpty());
    }

    // Случайные вопросы: отрицательное количество — должен вернуть пустой список
    @Test
    void getRandomQuestions_NegativeAmount_ShouldReturnEmptyList() {
        List<Question> result = questionService.getRandomQuestions(-1);
        assertTrue(result.isEmpty());
    }

    // Случайные вопросы: один вопрос — должен вернуть его
    @Test
    void getRandomQuestions_OneQuestion_ShouldReturnIt() {
        Question q = questionService.add("Q", "A");
        List<Question> result = questionService.getRandomQuestions(1);

        assertEquals(1, result.size());
        assertEquals(q, result.get(0));
    }

    // Случайные вопросы: количество равно размеру — должен вернуть все
    @Test
    void getRandomQuestions_AmountEqualsSize_ShouldReturnAll() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");

        List<Question> result = questionService.getRandomQuestions(2);

        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(q -> q.getQuestion().equals("Q1")));
        assertTrue(result.stream().anyMatch(q -> q.getQuestion().equals("Q2")));
    }

    // Случайные вопросы: количество больше размера — должен ограничить размером
    @Test
    void getRandomQuestions_AmountGreaterThanSize_ShouldLimitToSize() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");

        List<Question> result = questionService.getRandomQuestions(5);

        assertEquals(2, result.size()); // не больше, чем есть
    }
}
