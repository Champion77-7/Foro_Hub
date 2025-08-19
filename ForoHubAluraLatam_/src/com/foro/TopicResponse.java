package com.foro;


import com.foro.domain.topic.Topic;
import com.foro.domain.topic.TopicStatus;

import java.time.LocalDateTime;

public record TopicResponse(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        TopicStatus status
) {
    public static TopicResponse fromEntity(Topic topic) {
        return new TopicResponse(
                topic.getId(),
                topic.getTitulo(),
                topic.getMensaje(),
                topic.getFechaCreacion(),
                topic.getStatus()
        );
    }
}
