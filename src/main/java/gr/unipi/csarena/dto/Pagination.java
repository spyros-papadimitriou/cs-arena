package gr.unipi.csarena.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Pagination {

    private int page;
    private int size;
    private long totalElements;
    private int totalPages;

    public int getStartingCount() {
        return ((this.page - 1) * this.size);
    }

    public boolean hasPreviousPage() {
        return this.page > 1;
    }

    public boolean hasNextPage() {
        return this.page < this.totalPages;
    }

    public int getStartPage() {
        return Math.max(1, page - 3);
    }

    public int getEndPage() {
        return Math.min(page + 3, totalPages);
    }

    public int previousPage() {
        return Math.max(1, page - 1);
    }

    public int nextPage() {
        return Math.min(totalPages, page + 1);
    }
}
