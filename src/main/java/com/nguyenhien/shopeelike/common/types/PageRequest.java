package com.nguyenhien.shopeelike.common.types;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Simple page request container used across the application.
 * Provides safe defaults and a converter to Spring Data {@link Pageable}.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageRequest {

	private static final int DEFAULT_PAGE = 0;
	private static final int DEFAULT_SIZE = 20;
	private static final int MAX_SIZE = 200;

	@Builder.Default
	private int page = DEFAULT_PAGE;

	@Builder.Default
	private int size = DEFAULT_SIZE;

	private String sortBy;

	@Builder.Default
	private Sort.Direction direction = Sort.Direction.DESC;

	/**
	 * Convert this DTO to a Spring Data {@link Pageable} instance.
	 * Values are sanitized to avoid invalid page/size values.
	 */
	public Pageable toPageable() {
		int safePage = Math.max(0, this.page);
		int safeSize = Math.max(1, Math.min(this.size, MAX_SIZE));

		if (this.sortBy == null || this.sortBy.isBlank()) {
			return org.springframework.data.domain.PageRequest.of(safePage, safeSize);
		}

		Sort sort = Sort.by(this.direction == null ? Sort.Direction.DESC : this.direction, this.sortBy);
		return org.springframework.data.domain.PageRequest.of(safePage, safeSize, sort);
	}

	public static PageRequest of(int page, int size) {
		return PageRequest.builder()
				.page(page)
				.size(size)
				.build();
	}

	public static PageRequest of(int page, int size, String sortBy, Sort.Direction direction) {
		return PageRequest.builder()
				.page(page)
				.size(size)
				.sortBy(sortBy)
				.direction(direction == null ? Sort.Direction.DESC : direction)
				.build();
	}

}
