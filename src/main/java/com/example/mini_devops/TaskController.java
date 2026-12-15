package com.example.mini_devops;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final List<Map<String, Object>> tasks = new ArrayList<>();

    @GetMapping
    public List<Map<String, Object>> list() {
        return tasks;
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Map<String, String> body) {
        String title = body.get("title");
        if (title == null || title.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "title requis"));
        }
        Map<String, Object> task = Map.of("id", tasks.size() + 1, "title", title);
        tasks.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
    @GetMapping("/{id}")
public ResponseEntity<Map<String, Object>> getById(@PathVariable int id) {
    return tasks.stream()
            .filter(t -> t.get("id").equals(id))
            .findFirst()
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}
}