package pro.skyjava.course2.examinerservice.controller;

import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.ExaminerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exam")
public class ExamController {

    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping("/questions")
    public ResponseEntity<List<Question>> getQuestions(@RequestParam(required = false) Integer amount) {

        if (amount == null) {
            return ResponseEntity.badRequest().body(null);
        }


        List<Question> questions = examinerService.getQuestions(amount);

        return ResponseEntity.ok(questions);
    }
}
