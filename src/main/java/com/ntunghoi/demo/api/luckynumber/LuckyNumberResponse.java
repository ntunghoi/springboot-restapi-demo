package com.ntunghoi.demo.api.luckynumber;

import io.swagger.v3.oas.annotations.media.Schema;

public record LuckyNumberResponse(
    @Schema(description = "Lucky number generated", example = "13") int value) {
}
