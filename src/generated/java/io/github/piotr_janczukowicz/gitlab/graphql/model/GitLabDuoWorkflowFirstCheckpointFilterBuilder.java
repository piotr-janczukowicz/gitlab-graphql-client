package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowFirstCheckpointFilterBuilder {

    private String checkpointNs;

    private GitLabDuoWorkflowFirstCheckpointFilterBuilder() {}

    public static GitLabDuoWorkflowFirstCheckpointFilterBuilder builder() {
        return new GitLabDuoWorkflowFirstCheckpointFilterBuilder();
    }

    public static GitLabDuoWorkflowFirstCheckpointFilterBuilder builder(final GitLabDuoWorkflowFirstCheckpointFilter from) {
        return new GitLabDuoWorkflowFirstCheckpointFilterBuilder()
                .checkpointNs(from.checkpointNs());
    }

    public GitLabDuoWorkflowFirstCheckpointFilterBuilder checkpointNs(final String checkpointNs) {
        this.checkpointNs = checkpointNs;
        return this;
    }

    public GitLabDuoWorkflowFirstCheckpointFilter build() {
        return new GitLabDuoWorkflowFirstCheckpointFilter(checkpointNs);
    }
}
