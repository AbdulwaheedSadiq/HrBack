package zhc.go.tz.hrpayroll.utils;

import lombok.Data;

@Data
public class GenericResponse<T> {
    private Integer totalItems;
    private Integer totalPages;
    private Integer pageSize = 10;
    private Integer currentPage = 0;
    private T data;
}
