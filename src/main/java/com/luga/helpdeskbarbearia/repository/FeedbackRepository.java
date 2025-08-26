package com.luga.helpdeskbarbearia.repository;

import com.luga.helpdeskbarbearia.model.Feedback;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface FeedbackRepository extends JpaRepository <Feedback, Long> {
}
