package com.sos.dto.servico;

public record ModerationResult(
        boolean flagged,
        String categories,
        String categoryScores
) {
}