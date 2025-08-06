package com.example.feedbackapi.service;

import com.example.feedbackapi.entity.Feedback;
import java.util.List;

public interface FeedbackService {
    Feedback saveFeedback(Feedback feedback);
    List<Feedback> getAllFeedback();
}

