package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeProjectCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestAssigneeProjectCountFilterBuilder() {}

    public static GitLabMergeRequestAssigneeProjectCountFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeProjectCountFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeProjectCountFilterBuilder builder(final GitLabMergeRequestAssigneeProjectCountFilter from) {
        return new GitLabMergeRequestAssigneeProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestAssigneeProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestAssigneeProjectCountFilter build() {
        return new GitLabMergeRequestAssigneeProjectCountFilter(organizationId);
    }
}
