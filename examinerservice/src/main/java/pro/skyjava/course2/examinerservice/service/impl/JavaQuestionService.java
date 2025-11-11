package pro.skyjava.course2.examinerservice.service.impl;


import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.QuestionService;

import java.util.*;
import java.util.concurrent.CopyOnWriteArraySet;

public class JavaQuestionService implements QuestionService {

    // Используем CopyOnWriteArraySet для потокобезопасности
    private Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        if (question == null) {
            throw new IllegalArgumentException("Текст вопроса не может быть null");
        }
        if (answer == null) {
            throw new IllegalArgumentException("Текст ответа не может быть null");
        }
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        if (question == null) {
            throw new IllegalArgumentException("Объект Question не может быть null");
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
        return Collections.unmodifiableCollection(questions);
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