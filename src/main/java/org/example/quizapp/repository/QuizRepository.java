package org.example.quizapp.repository;

import org.example.quizapp.model.QuizQuestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class QuizRepository {

    private final JdbcTemplate jdbcTemplate;

    public QuizRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<QuizQuestion> getAllQuestions() {
        String sql = "SELECT * FROM quiz_question";
        return jdbcTemplate.query(sql, new QuizQuestionRowMapper());
    }

    public QuizQuestion getQuestionById(int id) {
        String sql = "SELECT * FROM quiz_question WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new QuizQuestionRowMapper(), id);
    }

    public void addQuestion(QuizQuestion q) {
        String sql = "INSERT INTO quiz_question (question, option_a, option_b, option_c, option_d, correct_option) VALUES (?,?,?,?,?,?)";
        jdbcTemplate.update(sql,
                q.getQuestion(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption()
        );
    }

    public QuizQuestion findById(Integer key) {

        return null;
    }


    public void saveQuestion(QuizQuestion q) {
    }
}
