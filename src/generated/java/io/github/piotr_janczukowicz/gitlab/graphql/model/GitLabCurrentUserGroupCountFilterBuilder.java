package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserGroupCountFilterBuilder {

    private String organizationId;

    private GitLabCurrentUserGroupCountFilterBuilder() {}

    public static GitLabCurrentUserGroupCountFilterBuilder builder() {
        return new GitLabCurrentUserGroupCountFilterBuilder();
    }

    public static GitLabCurrentUserGroupCountFilterBuilder builder(final GitLabCurrentUserGroupCountFilter from) {
        return new GitLabCurrentUserGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabCurrentUserGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCurrentUserGroupCountFilter build() {
        return new GitLabCurrentUserGroupCountFilter(organizationId);
    }
}
