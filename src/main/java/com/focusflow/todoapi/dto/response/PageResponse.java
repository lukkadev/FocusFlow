package com.focusflow.todoapi.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.Page;

import java.util.List;

// Wrapper de paginação simples, sem expor detalhes do Spring.
@Schema(description = "Resposta paginada padronizada da API")
public record PageResponse<T>(

        List<T> content,

        @Schema(example = "0")  int page,
        @Schema(example = "20") int size,
        @Schema(example = "127") long totalElements,
        @Schema(example = "7")   int totalPages,
        @Schema(example = "true") boolean first,
        @Schema(example = "false") boolean last
) {

    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }
}
