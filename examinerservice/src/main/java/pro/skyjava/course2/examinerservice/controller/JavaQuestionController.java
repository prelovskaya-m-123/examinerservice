package pro.skyjava.course2.examinerservice.controller;

import org.springframework.web.bind.annotation.*;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.QuestionService;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService service;

    public JavaQuestionController(QuestionService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public String addQuestion(@RequestParam("question") String question,
                              @RequestParam("answer") String answer) {
        Question newQuestion = service.add(question, answer);
        return "Вопрос добавлен успешно: " + newQuestion.getQuestion();
    }


    @GetMapping("/remove")
    public String removeQuestion(@RequestParam("question") String question,
                                 @RequestParam("answer") String answer) {
        Question searchQuestion = new Question(question, answer);
        Question removed = service.remove(searchQuestion);
        return "Вопрос удалён успешно: " + removed.getQuestion();
    }

    @GetMapping
    public Collection<Question> getAllQuestions() {
        return service.getAll();
    }
}


