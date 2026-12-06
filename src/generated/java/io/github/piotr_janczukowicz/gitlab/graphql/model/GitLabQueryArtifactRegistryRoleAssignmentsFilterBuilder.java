package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder {

    private List<String> resourceIds;
    private List<GitLabArtifactRegistryRole> roles;
    private List<String> assigneeIds;

    private GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder() {}

    public static GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder builder() {
        return new GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder();
    }

    public static GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder builder(final GitLabQueryArtifactRegistryRoleAssignmentsFilter from) {
        return new GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder()
                .resourceIds(from.resourceIds())
                .roles(from.roles())
                .assigneeIds(from.assigneeIds());
    }

    public GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder resourceIds(final List<String> resourceIds) {
        this.resourceIds = resourceIds;
        return this;
    }

    public GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder roles(final List<GitLabArtifactRegistryRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitLabQueryArtifactRegistryRoleAssignmentsFilterBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabQueryArtifactRegistryRoleAssignmentsFilter build() {
        return new GitLabQueryArtifactRegistryRoleAssignmentsFilter(resourceIds, roles, assigneeIds);
    }
}
