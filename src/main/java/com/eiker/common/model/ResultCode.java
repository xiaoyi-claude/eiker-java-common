package com.eiker.common.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Standard result/error codes shared across Eiker services.
 */
@Getter
@RequiredArgsConstructor
public enum ResultCode {

    /** Successful operation */
    SUCCESS(0, "success"),

    /** Caller sent invalid parameters */
    BAD_REQUEST(400, "Bad request"),

    /** Caller is not authenticated */
    UNAUTHORIZED(401, "Unauthorized"),

    /** Caller is authenticated but lacks permission */
    FORBIDDEN(403, "Forbidden"),

    /** Requested resource was not found */
    NOT_FOUND(404, "Not found"),

    /** Unhandled server-side failure */
    SERVER_ERROR(500, "Internal server error");

    /** Numeric code returned in the response body */
    private final int code;

    /** Human-readable message paired with the code */
    private final String msg;
}
