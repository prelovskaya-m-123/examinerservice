package pro.skyjava.course2.examinerservice.service.impl;

import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.ExaminerService;
import pro.skyjava.course2.examinerservice.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Количество вопросов должно быть положительным числом"
            );
        }

        Collection<Question> allQuestions = questionService.getAll();
        int totalQuestions = allQuestions.size();


        if (amount > totalQuestions) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    String.format(
                            "Невозможно выдать %d вопросов: доступно только %d",
                            amount, totalQuestions
                    )
            );
        }

        Set<Question> uniqueQuestions = new HashSet<>();


        while (uniqueQuestions.size() < amount) {
            Question randomQuestion = questionService.getRandomQuestion();
            if (randomQuestion == null) {
                break;
            }
            uniqueQuestions.add(randomQuestion);
        }

        if (uniqueQuestions.size() < amount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    String.format(
                            "Не удалось собрать %d уникальных вопросов. Доступно только %d уникальных",
                            amount, uniqueQuestions.size()
                    )
            );
        }

        return new ArrayList<>(uniqueQuestions);
    }
}
