package pro.skyjava.course2.examinerservice.service.impl;

import org.springframework.stereotype.Service;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.QuestionService;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {

        if (question == null || question.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст вопроса не может быть null или пустым");
        }
        if (answer == null || answer.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст ответа не может быть null или пустым");
        }

        Question newQuestion = new Question(question.trim(), answer.trim());
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        if (question == null) {
            throw new IllegalArgumentException("Объект Question не может быть null");
        }

        if (question.getQuestion() == null || question.getQuestion().trim().isEmpty()) {
            throw new IllegalArgumentException("Вопрос не может быть пустым");
        }
        if (question.getAnswer() == null || question.getAnswer().trim().isEmpty()) {
            throw new IllegalArgumentException("Ответ не может быть пустым");
        }

        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        if (question == null) {
            throw new IllegalArgumentException("Объект Question не может быть null");
        }

        if (questions.remove(question)) {
            return question;
        }
        return null;
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableCollection(new ArrayList<>(questions));
    }

    @Override
    public Question getRandomQuestion() {
        List<Question> randomList = getRandomQuestions(1);

        if (randomList.isEmpty()) {
            return null;
        } else {
            return randomList.get(0);
        }
    }

    @Override
    public List<Question> getRandomQuestions(int amount) {
        if (amount <= 0 || questions.isEmpty()) {
            return Collections.emptyList();
        }

        List<Question> available = new ArrayList<>(questions);
        List<Question> result = new ArrayList<>();
        int max = Math.min(amount, available.size());

        for (int i = 0; i < max; i++) {
            int randomIndex = random.nextInt(available.size());
            result.add(available.get(randomIndex));
            available.remove(randomIndex);
        }

        return result;
    }
}