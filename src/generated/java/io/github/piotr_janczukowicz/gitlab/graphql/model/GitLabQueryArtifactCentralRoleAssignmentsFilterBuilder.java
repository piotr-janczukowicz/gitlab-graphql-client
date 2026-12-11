package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder {

    private List<String> resourceIds;
    private List<GitLabArtifactCentralRole> roles;
    private List<String> assigneeIds;

    private GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder() {}

    public static GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder builder() {
        return new GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder();
    }

    public static GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder builder(final GitLabQueryArtifactCentralRoleAssignmentsFilter from) {
        return new GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder()
                .resourceIds(from.resourceIds())
                .roles(from.roles())
                .assigneeIds(from.assigneeIds());
    }

    public GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder resourceIds(final List<String> resourceIds) {
        this.resourceIds = resourceIds;
        return this;
    }

    public GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder roles(final List<GitLabArtifactCentralRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitLabQueryArtifactCentralRoleAssignmentsFilterBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabQueryArtifactCentralRoleAssignmentsFilter build() {
        return new GitLabQueryArtifactCentralRoleAssignmentsFilter(resourceIds, roles, assigneeIds);
    }
}
