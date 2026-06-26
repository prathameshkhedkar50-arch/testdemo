package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/demos")
@Validated
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @PostMapping
    public ResponseEntity<Demo> createDemo(@Valid @RequestBody Demo demo) {
        return new ResponseEntity<>(demoService.createDemo(demo), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Demo>> getAllDemos() {
        return new ResponseEntity<>(demoService.getAllDemos(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Demo> getDemoById(@PathVariable Long id) {
        Optional<Demo> demo = demoService.getDemoById(id);
        if (demo.isPresent()) {
            return new ResponseEntity<>(demo.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Demo> updateDemo(@PathVariable Long id, @Valid @RequestBody Demo demoDetails) {
        try {
            return new ResponseEntity<>(demoService.updateDemo(id, demoDetails), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDemo(@PathVariable Long id) {
        try {
            demoService.deleteDemo(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
