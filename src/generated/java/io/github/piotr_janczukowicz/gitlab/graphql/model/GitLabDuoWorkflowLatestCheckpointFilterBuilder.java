package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowLatestCheckpointFilterBuilder {

    private String checkpointNs;

    private GitLabDuoWorkflowLatestCheckpointFilterBuilder() {}

    public static GitLabDuoWorkflowLatestCheckpointFilterBuilder builder() {
        return new GitLabDuoWorkflowLatestCheckpointFilterBuilder();
    }

    public static GitLabDuoWorkflowLatestCheckpointFilterBuilder builder(final GitLabDuoWorkflowLatestCheckpointFilter from) {
        return new GitLabDuoWorkflowLatestCheckpointFilterBuilder()
                .checkpointNs(from.checkpointNs());
    }

    public GitLabDuoWorkflowLatestCheckpointFilterBuilder checkpointNs(final String checkpointNs) {
        this.checkpointNs = checkpointNs;
        return this;
    }

    public GitLabDuoWorkflowLatestCheckpointFilter build() {
        return new GitLabDuoWorkflowLatestCheckpointFilter(checkpointNs);
    }
}
