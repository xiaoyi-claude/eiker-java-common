package com.eiker.common.model;

import lombok.Data;

import java.util.List;

/**
 * Generic pagination result returned by list/search endpoints.
 *
 * @param <T> type of a single record in the result set
 */
@Data
public class PageResult<T> {

    /** Current page number, 1-based. */
    private long page;

    /** Maximum number of records per page. */
    private long size;

    /** Total number of records matching the query, regardless of pagination. */
    private long total;

    /** Records on the current page; never {@code null}, may be empty. */
    private List<T> records;

    /**
     * Construct a {@link PageResult} from its constituent parts.
     *
     * @param <T>     record type
     * @param page    current page number (1-based)
     * @param size    page size
     * @param total   total matching record count
     * @param records records for this page
     * @return populated PageResult
     */
    public static <T> PageResult<T> of(long page, long size, long total, List<T> records) {
        PageResult<T> result = new PageResult<>();
        result.page = page;
        result.size = size;
        result.total = total;
        result.records = records;
        return result;
    }

    /**
     * Calculate the total number of pages given the current {@link #size}.
     *
     * @return number of pages; 0 when {@link #size} is 0
     */
    public long getTotalPages() {
        if (size == 0) {
            return 0;
        }
        return (total + size - 1) / size;
    }

    /**
     * Return {@code true} when this is the last page.
     *
     * @return whether no further pages exist
     */
    public boolean isLast() {
        return page >= getTotalPages();
    }
}
