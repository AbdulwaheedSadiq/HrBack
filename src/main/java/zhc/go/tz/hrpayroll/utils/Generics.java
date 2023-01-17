package zhc.go.tz.hrpayroll.utils;

import org.springframework.stereotype.Component;

@Component
public class Generics {

    public Integer GetTotalNumberOfPages(Integer totalCount) {
        Integer pageSize = 10;
        Integer results;

        if (totalCount % pageSize == 0) {
            results = totalCount / pageSize;
        } else {
            results = totalCount / pageSize + 1;
        }

        return results;
    }
}
