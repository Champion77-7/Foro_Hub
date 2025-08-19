package com.foro;

import com.foro.domain.topic.TopicService;
import com.foro.web.dto.TopicRequest;
import com.foro.web.dto.TopicResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicController {

    private final TopicService service;

    public TopicController(TopicService service) {
        this.service = service;
    }

    @GetMapping
    public List<TopicResponse> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<TopicResponse> crear(@RequestBody TopicRequest request) {
        return ResponseEntity.ok(service.crear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtener(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicResponse> actualizar(
            @PathVariable Long id,
            @RequestBody TopicRequest request
    ) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
