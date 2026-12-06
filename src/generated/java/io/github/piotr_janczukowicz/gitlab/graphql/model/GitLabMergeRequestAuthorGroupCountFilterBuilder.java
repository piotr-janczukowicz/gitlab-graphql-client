package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorGroupCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestAuthorGroupCountFilterBuilder() {}

    public static GitLabMergeRequestAuthorGroupCountFilterBuilder builder() {
        return new GitLabMergeRequestAuthorGroupCountFilterBuilder();
    }

    public static GitLabMergeRequestAuthorGroupCountFilterBuilder builder(final GitLabMergeRequestAuthorGroupCountFilter from) {
        return new GitLabMergeRequestAuthorGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestAuthorGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestAuthorGroupCountFilter build() {
        return new GitLabMergeRequestAuthorGroupCountFilter(organizationId);
    }
}
