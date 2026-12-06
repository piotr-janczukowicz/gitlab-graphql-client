package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEnvironmentDeploymentsFilterBuilder {

    private List<GitLabDeploymentStatus> statuses;
    private GitLabDeploymentsOrderByInput orderBy;

    private GitLabEnvironmentDeploymentsFilterBuilder() {}

    public static GitLabEnvironmentDeploymentsFilterBuilder builder() {
        return new GitLabEnvironmentDeploymentsFilterBuilder();
    }

    public static GitLabEnvironmentDeploymentsFilterBuilder builder(final GitLabEnvironmentDeploymentsFilter from) {
        return new GitLabEnvironmentDeploymentsFilterBuilder()
                .statuses(from.statuses())
                .orderBy(from.orderBy());
    }

    public GitLabEnvironmentDeploymentsFilterBuilder statuses(final List<GitLabDeploymentStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabEnvironmentDeploymentsFilterBuilder orderBy(final GitLabDeploymentsOrderByInput orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabEnvironmentDeploymentsFilter build() {
        return new GitLabEnvironmentDeploymentsFilter(statuses, orderBy);
    }
}
