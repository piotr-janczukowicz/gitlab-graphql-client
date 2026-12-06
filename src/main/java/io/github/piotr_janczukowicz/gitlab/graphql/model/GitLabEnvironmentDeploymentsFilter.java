package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabEnvironmentDeploymentsFilter(
        @Nullable List<GitLabDeploymentStatus> statuses,
        @Nullable GitLabDeploymentsOrderByInput orderBy) {
    public GitLabEnvironmentDeploymentsFilter {
        statuses = ListUtils.copy(statuses);
    }
}
