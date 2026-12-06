package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserGroupCountFilterBuilder {

    private String organizationId;

    private GitLabAutocompletedUserGroupCountFilterBuilder() {}

    public static GitLabAutocompletedUserGroupCountFilterBuilder builder() {
        return new GitLabAutocompletedUserGroupCountFilterBuilder();
    }

    public static GitLabAutocompletedUserGroupCountFilterBuilder builder(final GitLabAutocompletedUserGroupCountFilter from) {
        return new GitLabAutocompletedUserGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabAutocompletedUserGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabAutocompletedUserGroupCountFilter build() {
        return new GitLabAutocompletedUserGroupCountFilter(organizationId);
    }
}
