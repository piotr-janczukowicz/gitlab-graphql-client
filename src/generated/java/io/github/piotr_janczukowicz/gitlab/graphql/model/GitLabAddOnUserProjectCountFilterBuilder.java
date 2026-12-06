package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserProjectCountFilterBuilder {

    private String organizationId;

    private GitLabAddOnUserProjectCountFilterBuilder() {}

    public static GitLabAddOnUserProjectCountFilterBuilder builder() {
        return new GitLabAddOnUserProjectCountFilterBuilder();
    }

    public static GitLabAddOnUserProjectCountFilterBuilder builder(final GitLabAddOnUserProjectCountFilter from) {
        return new GitLabAddOnUserProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabAddOnUserProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabAddOnUserProjectCountFilter build() {
        return new GitLabAddOnUserProjectCountFilter(organizationId);
    }
}
