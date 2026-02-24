package com.nguyenhien.shopeelike.common.types;

import java.util.Collection;

import org.springframework.hateoas.Links;
import org.springframework.hateoas.PagedModel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PageResponse<T> {
    private Collection<T> data;

    private PagedModel.PageMetadata page;

    private Links links;

}
