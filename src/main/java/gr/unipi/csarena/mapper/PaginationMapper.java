package gr.unipi.csarena.mapper;

import gr.unipi.csarena.dto.Pagination;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class PaginationMapper {

    public Pagination toPagination(Page<?> page) {
        Pagination pagination = new Pagination();
        pagination.setPage(page.getNumber() + 1);
        pagination.setSize(page.getSize());
        pagination.setTotalElements(page.getTotalElements());
        pagination.setTotalPages(page.getTotalPages());

        return pagination;
    }
}
