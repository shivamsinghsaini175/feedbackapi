package com.example.feedbackapi.service;

import com.example.feedbackapi.entity.Feedback;
import com.example.feedbackapi.repository.FeedbackRepository;
import com.example.feedbackapi.service.impl.FeedbackServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FeedbackServiceTest {

    private FeedbackRepository repository;
    private FeedbackService service;

    @BeforeEach
    void setup() {
        repository = mock(FeedbackRepository.class);
        service = new FeedbackServiceImpl(repository);
    }

    @Test
    void testSaveFeedback() {
        Feedback feedback = new Feedback();
        feedback.setName("Alice");
        feedback.setEmail("alice@example.com");
        feedback.setMessage("Sample feedback message.");

        when(repository.save(any(Feedback.class))).thenReturn(feedback);

        Feedback result = service.saveFeedback(feedback);
        assertEquals("Alice", result.getName());
        verify(repository, times(1)).save(feedback);
    }

    @Test
    void testGetAllFeedback() {
        when(repository.findAll()).thenReturn(List.of(new Feedback()));
        List<Feedback> list = service.getAllFeedback();
        assertEquals(1, list.size());
        verify(repository, times(1)).findAll();
    }
}
