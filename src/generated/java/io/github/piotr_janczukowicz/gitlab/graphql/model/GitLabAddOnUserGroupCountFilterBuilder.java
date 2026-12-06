package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserGroupCountFilterBuilder {

    private String organizationId;

    private GitLabAddOnUserGroupCountFilterBuilder() {}

    public static GitLabAddOnUserGroupCountFilterBuilder builder() {
        return new GitLabAddOnUserGroupCountFilterBuilder();
    }

    public static GitLabAddOnUserGroupCountFilterBuilder builder(final GitLabAddOnUserGroupCountFilter from) {
        return new GitLabAddOnUserGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabAddOnUserGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabAddOnUserGroupCountFilter build() {
        return new GitLabAddOnUserGroupCountFilter(organizationId);
    }
}
