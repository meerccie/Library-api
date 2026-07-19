package com.github.meerccie.library_api.common.exception;

import java.time.LocalDateTime;

import com.github.meerccie.library_api.common.constant.ErrorCode;

public record ApiError(
        LocalDateTime timestamp,
        int status,
        ErrorCode errorCode,
        String message
) {
}