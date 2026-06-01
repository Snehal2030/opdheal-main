package com.krishna.opdheal.repository;

import com.krishna.opdheal.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByDoctorId(String doctorId);
}
