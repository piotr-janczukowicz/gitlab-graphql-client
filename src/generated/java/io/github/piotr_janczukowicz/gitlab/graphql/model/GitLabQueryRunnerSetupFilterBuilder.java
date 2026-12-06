package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryRunnerSetupFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabQueryRunnerSetupFilterBuilder() {}

    public static GitLabQueryRunnerSetupFilterBuilder builder() {
        return new GitLabQueryRunnerSetupFilterBuilder();
    }

    public static GitLabQueryRunnerSetupFilterBuilder builder(final GitLabQueryRunnerSetupFilter from) {
        return new GitLabQueryRunnerSetupFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabQueryRunnerSetupFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryRunnerSetupFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabQueryRunnerSetupFilter build() {
        return new GitLabQueryRunnerSetupFilter(projectId, groupId);
    }
}
