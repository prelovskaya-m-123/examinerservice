package pro.skyjava.course2.examinerservice.service;

import pro.skyjava.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Сервис для управления экзаменационными вопросами по предметам.
 * Поддерживает CRUD и выдачу случайных вопросов для экзамена.
 */
public interface QuestionService {

    /**
     * Получить случайный набор вопросов для экзамена.
     * @param amount количество вопросов, которое нужно вернуть
     * @return список из `amount` случайных вопросов (или меньше, если в хранилище недостаточно)
     */
    List<Question> getRandomQuestions(int amount);

    /**
     * Добавить вопрос.
     * @param question текст вопроса
     * @param answer текст ответа
     * @return сохранённый объект Question
     * @throws IllegalArgumentException если question или answer == null
     */
    Question add(String question, String answer);

    /**
     * Добавить существующий объект вопроса.
     * @param question объект Question (не null)
     * @return тот же объект Question
     * @throws IllegalArgumentException если question == null
     */
    Question add(Question question);

    /**
     * Удалить вопрос.
     * @param question объект вопроса для удаления (не null)
     * @return удалённый объект Question, если он существовал; null — если не найден
     * @throws IllegalArgumentException если question == null
     */
    Question remove(Question question);

    /**
     * Получить все вопросы.
     * @return неизменяемую коллекцию всех вопросов
     */
    Collection<Question> getAll();

    /**
     * Получить один случайный вопрос.
     * @return случайный вопрос или null, если вопросов нет
     */
    Question getRandomQuestion();

    /**
     * Найти вопрос по ID.
     * @param id идентификатор вопроса
     * @return Optional с вопросом или пустой, если не найден
     */
}





