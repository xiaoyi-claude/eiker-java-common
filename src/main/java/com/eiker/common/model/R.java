package com.eiker.common.model;

import lombok.Data;

/**
 * Unified API response envelope used by all Eiker services.
 *
 * @param <T> type of the payload carried in {@link #data}
 */
@Data
public class R<T> {

    /** Numeric result code; 0 means success, any other value signals an error. */
    private int code;

    /** Human-readable description of the result. */
    private String msg;

    /** Optional response payload; {@code null} for void operations. */
    private T data;

    private R() {
    }

    /**
     * Build a successful response with no payload.
     *
     * @param <T> payload type
     * @return successful R instance
     */
    public static <T> R<T> ok() {
        R<T> r = new R<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.msg = ResultCode.SUCCESS.getMsg();
        return r;
    }

    /**
     * Build a successful response carrying a payload.
     *
     * @param <T>  payload type
     * @param data response payload
     * @return successful R instance with data
     */
    public static <T> R<T> ok(T data) {
        R<T> r = ok();
        r.data = data;
        return r;
    }

    /**
     * Build a failure response using a predefined {@link ResultCode}.
     *
     * @param <T>        payload type
     * @param resultCode result code enum entry
     * @return failure R instance
     */
    public static <T> R<T> fail(ResultCode resultCode) {
        return fail(resultCode.getCode(), resultCode.getMsg());
    }

    /**
     * Build a failure response with a custom message (code defaults to -1).
     *
     * @param <T> payload type
     * @param msg error message
     * @return failure R instance
     */
    public static <T> R<T> fail(String msg) {
        return fail(-1, msg);
    }

    /**
     * Build a failure response with an explicit code and message.
     *
     * @param <T>  payload type
     * @param code numeric error code
     * @param msg  error message
     * @return failure R instance
     */
    public static <T> R<T> fail(int code, String msg) {
        R<T> r = new R<>();
        r.code = code;
        r.msg = msg;
        return r;
    }

    /**
     * Return {@code true} when this response represents a successful operation.
     *
     * @return whether the code equals 0
     */
    public boolean isOk() {
        return this.code == ResultCode.SUCCESS.getCode();
    }
}
