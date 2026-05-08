package com.innovationhub.service;

import com.innovationhub.entity.Invention;
import com.innovationhub.entity.Manufacturer;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MatchingEngine {

    public int calculateScore(Invention i, Manufacturer m) {

        int score = 0;

        // 1. Category match
        if (m.getIndustryType() != null &&
                m.getIndustryType().toLowerCase()
                        .contains(i.getCategory().toLowerCase())) {
            score += 30;
        }

        // 2. Complexity fit
        if (m.getCapabilityLevel() >= i.getProductionComplexity()) {
            score += 25;
        } else {
            score -= 10;
        }

        // 3. Tech compatibility
        if (m.getTechLevel() >= i.getInnovationLevel()) {
            score += 20;
        }

        // 4. Scalability
        if (i.getScalabilityScore() > 7 && m.getProductionCapacity() > 10000) {
            score += 15;
        }

        // 5. Startup friendliness
        if (Boolean.TRUE.equals(m.getAcceptsStartups())) {
            score += 10;
        }

        // 6. randomness (real-world uncertainty simulation)
        score += new Random().nextInt(10);

        return Math.min(score, 100);
    }
}