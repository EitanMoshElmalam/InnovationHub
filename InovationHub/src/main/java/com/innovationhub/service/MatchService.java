package com.innovationhub.service;

import com.innovationhub.entity.Invention;
import com.innovationhub.entity.Manufacturer;
import com.innovationhub.entity.MatchResult;
import com.innovationhub.repository.ManufacturerRepository;
import com.innovationhub.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MatchService {

    @Autowired
    private ManufacturerRepository manufacturerRepo;

    @Autowired
    private MatchRepository matchRepo;

    @Autowired
    private MatchingEngine engine;

    public List<MatchResult> runMatch(Invention invention) {

        List<Manufacturer> manufacturers = manufacturerRepo.findAll();

        List<MatchResult> results = new ArrayList<>();

        for (Manufacturer m : manufacturers) {

            int score = engine.calculateScore(invention, m);

            if (score >= 60) {

                MatchResult r = new MatchResult();
                r.setInventionId(invention.getId());
                r.setManufacturerId(m.getId());
                r.setScore(score);

                r.setReasoning(
                        "Matched based on category, capability and scalability analysis"
                );

                r.setStatus("NEW");

                results.add(matchRepo.save(r));
            }
        }

        return results;
    }
}
