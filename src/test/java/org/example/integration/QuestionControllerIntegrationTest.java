package org.example.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.request.QuestionRequest;
import org.example.entity.Question;
import org.example.entity.Quiz;
import org.example.repository.QuestionRepository;
import org.example.repository.QuizRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class QuestionControllerIntegrationTest {

    @Container
    private static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17.5")
            .withDatabaseName(System.getenv().getOrDefault("DB_NAME", "testdb"))
            .withUsername(System.getenv().getOrDefault("DB_USERNAME", "testuser"))
            .withPassword(System.getenv().getOrDefault("DB_PASSWORD", "testpass"));

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    private Quiz quiz;

    @BeforeEach
    public void setup() {
        questionRepository.deleteAll();
        quizRepository.deleteAll();

        quiz = new Quiz();
        quiz.setTitle("Sample Quiz");
        quiz = quizRepository.save(quiz);
    }

    @Test
    public void testCreateQuestionWithOptions() throws Exception {
        QuestionRequest request = new QuestionRequest();
        request.setText("What is 2+2?");
        request.setType("SINGLE_CHOICE");
        request.setQuizId(quiz.getId());

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/api/questions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("What is 2+2?"));
    }

    @Test
    public void testDeleteQuestion() throws Exception {
        Question question = new Question();
        question.setText("To delete");
        question.setType(Question.QuestionType.valueOf("SINGLE_CHOICE"));
        question.setQuiz(quiz);
        question = questionRepository.save(question);

        mockMvc.perform(delete("/api/questions/{id}", question.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/questions/{id}", question.getId()))
                .andExpect(status().isNotFound());
    }
}
