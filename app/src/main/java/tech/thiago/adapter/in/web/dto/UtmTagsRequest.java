package tech.thiago.adapter.in.web.dto;

import tech.thiago.core.domain.UtmTags;

public record UtmTagsRequest(
        String source,
        String medium,
        String campain,
        String content
) {
    public UtmTags toDomain() {
        return new UtmTags(
                this.source,
                this.medium,
                this.campain,
                this.content
        );
    }
}
