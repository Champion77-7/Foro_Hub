package com.foro;

import com.foro.web.dto.TopicRequest;
import com.foro.web.dto.TopicResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicService {
    private final TopicRepository repository;

    public TopicService(TopicRepository repository) {
        this.repository = repository;
    }

    public List<TopicResponse> listar() {
        return repository.findAll().stream()
                .map(TopicResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public TopicResponse crear(TopicRequest request) {
        Topic topic = Topic.builder()
                .titulo(request.titulo())
                .mensaje(request.mensaje())
                .fechaCreacion(LocalDateTime.now())
                .status(TopicStatus.ABIERTO)
                .build();

        Topic saved = repository.save(topic);
        return TopicResponse.fromEntity(saved);
    }

    public TopicResponse obtener(Long id) {
        return repository.findById(id)
                .map(TopicResponse::fromEntity)
                .orElseThrow(() -> new RuntimeException("Topic no encontrado"));
    }

    public TopicResponse actualizar(Long id, TopicRequest request) {
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topic no encontrado"));

        topic.setTitulo(request.titulo());
        topic.setMensaje(request.mensaje());

        Topic updated = repository.save(topic);
        return TopicResponse.fromEntity(updated);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Topic no encontrado");
        }
        repository.deleteById(id);
    }
}
