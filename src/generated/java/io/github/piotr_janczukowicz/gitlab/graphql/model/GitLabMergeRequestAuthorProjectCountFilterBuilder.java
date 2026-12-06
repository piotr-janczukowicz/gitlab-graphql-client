package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorProjectCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestAuthorProjectCountFilterBuilder() {}

    public static GitLabMergeRequestAuthorProjectCountFilterBuilder builder() {
        return new GitLabMergeRequestAuthorProjectCountFilterBuilder();
    }

    public static GitLabMergeRequestAuthorProjectCountFilterBuilder builder(final GitLabMergeRequestAuthorProjectCountFilter from) {
        return new GitLabMergeRequestAuthorProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestAuthorProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestAuthorProjectCountFilter build() {
        return new GitLabMergeRequestAuthorProjectCountFilter(organizationId);
    }
}
