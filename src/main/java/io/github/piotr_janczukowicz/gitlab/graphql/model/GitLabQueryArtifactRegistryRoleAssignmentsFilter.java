package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryArtifactRegistryRoleAssignmentsFilter(
        @Nullable List<String> resourceIds,
        @Nullable List<GitLabArtifactRegistryRole> roles,
        @Nullable List<String> assigneeIds) {
    public GitLabQueryArtifactRegistryRoleAssignmentsFilter {
        resourceIds = ListUtils.copy(resourceIds);
        roles = ListUtils.copy(roles);
        assigneeIds = ListUtils.copy(assigneeIds);
    }
}
