package com.codenbugs.wallet.common.infrastructure.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@ResponseStatus(value = BAD_REQUEST)
public class NotificationSendException extends RuntimeException {
    public NotificationSendException(String message) {
        super(message);
    }
}

