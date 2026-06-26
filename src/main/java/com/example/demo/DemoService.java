package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class DemoService {

    private final DemoRepository demoRepository;

    public DemoService(DemoRepository demoRepository) {
        this.demoRepository = demoRepository;
    }

    public List<Demo> getAllDemos() {
        return demoRepository.findAll();
    }

    public Optional<Demo> getDemoById(Long id) {
        return demoRepository.findById(id);
    }

    public Demo createDemo(@Valid Demo demo) {
        return demoRepository.save(demo);
    }

    public Demo updateDemo(Long id, @Valid Demo demoDetails) {
        Demo demo = demoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demo not found"));
        demo.setName(demoDetails.getName());
        return demoRepository.save(demo);
    }

    public void deleteDemo(Long id) {
        demoRepository.deleteById(id);
    }
}
