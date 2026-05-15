package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

final class PageMapper {
    private PageMapper() {}

    static Pageable toPageable(PageQuery q) {
        Sort sort = q.sortBy() == null || q.sortBy().isBlank()
                ? Sort.unsorted()
                : Sort.by(q.asc() ? Sort.Direction.ASC : Sort.Direction.DESC, q.sortBy());
        return PageRequest.of(q.page(), q.size(), sort);
    }

    static <T> Page<T> toDomain(org.springframework.data.domain.Page<T> p) {
        return Page.of(p.getContent(), p.getNumber(), p.getSize(), p.getTotalElements());
    }
}
