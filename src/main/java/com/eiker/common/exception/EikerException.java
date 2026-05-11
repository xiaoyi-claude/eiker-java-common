package com.eiker.common.exception;

import com.eiker.common.model.ResultCode;
import lombok.Getter;

/**
 * Base unchecked exception for all Eiker business errors.
 * Carries a numeric {@link #code} that maps to an HTTP status or domain-specific value.
 */
@Getter
public class EikerException extends RuntimeException {

    /** Numeric error code surfaced in the API response. */
    private final int code;

    /**
     * Construct with a generic error code (-1) and a message.
     *
     * @param message human-readable description of the error
     */
    public EikerException(String message) {
        super(message);
        this.code = -1;
    }

    /**
     * Construct from a predefined {@link ResultCode}.
     *
     * @param resultCode standard result code enum entry
     */
    public EikerException(ResultCode resultCode) {
        super(resultCode.getMsg());
        this.code = resultCode.getCode();
    }

    /**
     * Construct with an explicit code and message.
     *
     * @param code    numeric error code
     * @param message human-readable description of the error
     */
    public EikerException(int code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * Construct with an explicit code, message, and root cause.
     *
     * @param code    numeric error code
     * @param message human-readable description of the error
     * @param cause   underlying exception
     */
    public EikerException(int code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }
}
