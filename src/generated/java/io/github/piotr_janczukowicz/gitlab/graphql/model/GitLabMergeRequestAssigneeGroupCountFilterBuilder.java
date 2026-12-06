package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeGroupCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestAssigneeGroupCountFilterBuilder() {}

    public static GitLabMergeRequestAssigneeGroupCountFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeGroupCountFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeGroupCountFilterBuilder builder(final GitLabMergeRequestAssigneeGroupCountFilter from) {
        return new GitLabMergeRequestAssigneeGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestAssigneeGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestAssigneeGroupCountFilter build() {
        return new GitLabMergeRequestAssigneeGroupCountFilter(organizationId);
    }
}
