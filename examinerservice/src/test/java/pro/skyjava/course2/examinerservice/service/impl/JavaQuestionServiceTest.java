package pro.skyjava.course2.examinerservice.service.impl;

import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.QuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private QuestionService questionService;
    private static final String VALID_QUESTION = "Вопрос?";
    private static final String VALID_ANSWER = "Ответ";
    private static final String EMPTY_STRING = "   ";
    private Question validQuestion;

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
        validQuestion = new Question(VALID_QUESTION, VALID_ANSWER);
    }

    // Тесты для add(String, String)

    @Test
    void addQuestion_ValidInput_ShouldAddQuestion() {
        Question question = questionService.add(VALID_QUESTION, VALID_ANSWER);

        assertNotNull(question);
        assertEquals(VALID_QUESTION, question.getQuestion());
        assertEquals(VALID_ANSWER, question.getAnswer());
    }

    @Test
    void addQuestion_InvalidInputs_ShouldThrowException() {
        // null question
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(null, VALID_ANSWER)
        );
        assertEquals("Текст вопроса не может быть null или пустым", exception.getMessage());

        // empty question
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(EMPTY_STRING, VALID_ANSWER)
        );
        assertEquals("Текст вопроса не может быть null или пустым", exception.getMessage());
        // null answer
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(VALID_QUESTION, null)
        );
        assertEquals("Текст ответа не может быть null или пустым", exception.getMessage());
        // empty answer
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(VALID_QUESTION, EMPTY_STRING)
        );
        assertEquals("Текст ответа не может быть null или пустым", exception.getMessage());
    }

    // Tесты для add(Question)

    @Test
    void addQuestionObject_ValidInput_ShouldAdd() {
        Question result = questionService.add(validQuestion);

        assertEquals(validQuestion, result);
        assertTrue(questionService.getAll().contains(validQuestion));
    }

    @Test
    void addQuestionObject_InvalidInputs_ShouldThrow() {
        // null
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(null)
        );
        assertEquals("Объект Question не может быть null", exception.getMessage());
        // empty question
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(new Question("", VALID_ANSWER))
        );
        assertEquals("Вопрос не может быть пустым", exception.getMessage());
        // empty answer
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.add(new Question(VALID_QUESTION, ""))
        );
        assertEquals("Ответ не может быть пустым", exception.getMessage());
    }

    // Тесты для remove()

    @Test
    void removeQuestion_Existing_ShouldReturnQuestion() {
        Question q = questionService.add(VALID_QUESTION, VALID_ANSWER);
        Question removed = questionService.remove(q);


        assertEquals(q, removed);
        assertFalse(questionService.getAll().contains(q));
    }

    @Test
    void removeQuestion_Null_ShouldThrow() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> questionService.remove(null)
        );
        assertEquals("Объект Question не может быть null", exception.getMessage());
    }

    @Test
    void removeQuestion_NotExisting_ShouldReturnNull() {
        Question q = new Question("X", "Y");
        Question result = questionService.remove(q);
        assertNull(result);
    }

    // Тесты для getAll()

    @Test
    void getAll_AfterAdd_ShouldContainQuestions() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");

        Collection<Question> all = questionService.getAll();
        assertEquals(2, all.size());
        assertTrue(all.stream().anyMatch(q -> q.getQuestion().equals("Q1")));
        assertTrue(all.stream().anyMatch(q -> q.getQuestion().equals("Q2")));
    }

    @Test
    void getAll_UnmodifiableCollection() {
        Collection<Question> all = questionService.getAll();
        assertThrows(
                UnsupportedOperationException.class,
                () -> all.add(new Question("X", "Y"))
        );
    }

    //Тесты для getRandomQuestion()

    @Test
    void getRandomQuestion_EmptyStore_ShouldReturnNull() {
        Question random = questionService.getRandomQuestion();
        assertNull(random);
    }

    @Test
    void getRandomQuestion_WithData_ShouldReturnQuestion() {
        Question q = questionService.add(VALID_QUESTION, VALID_ANSWER);
        Question random = questionService.getRandomQuestion();
        assertEquals(q, random);
    }

    // Тесты для getRandomQuestions(int n)

    @Test
    void getRandomQuestions_WithInvalidN_ShouldReturnEmptyList() {
        assertTrue(questionService.getRandomQuestions(0).isEmpty());
        assertTrue(questionService.getRandomQuestions(-1).isEmpty());
    }

    @Test
    void getRandomQuestions_WithValidN_ShouldReturnUniqueQuestions() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");
        questionService.add("Q3", "A3");

        List<Question> result = questionService.getRandomQuestions(2);

        assertEquals(2, result.size());
        assertEquals(new HashSet<>(result).size(), result.size());
    }

    @Test
    void getRandomQuestions_WithNExceedingSize_ShouldReturnAllQuestions() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");

        List<Question> result = questionService.getRandomQuestions(5);

        assertEquals(2, result.size());
        assertEquals(new HashSet<>(result).size(), result.size());
        assertTrue(result.contains(new Question("Q1", "A1")));
        assertTrue(result.contains(new Question("Q2", "A2")));
    }
}