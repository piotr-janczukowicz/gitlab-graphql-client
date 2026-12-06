package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitReferencesTippingTagsFilterBuilder {

    private Integer limit;

    private GitLabCommitReferencesTippingTagsFilterBuilder() {}

    public static GitLabCommitReferencesTippingTagsFilterBuilder builder() {
        return new GitLabCommitReferencesTippingTagsFilterBuilder();
    }

    public static GitLabCommitReferencesTippingTagsFilterBuilder builder(final GitLabCommitReferencesTippingTagsFilter from) {
        return new GitLabCommitReferencesTippingTagsFilterBuilder()
                .limit(from.limit());
    }

    public GitLabCommitReferencesTippingTagsFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabCommitReferencesTippingTagsFilter build() {
        return new GitLabCommitReferencesTippingTagsFilter(limit);
    }
}
