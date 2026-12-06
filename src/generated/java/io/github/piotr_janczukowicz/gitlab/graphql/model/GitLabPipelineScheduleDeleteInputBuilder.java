package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineScheduleDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineScheduleDeleteInputBuilder() {}

    public static GitLabPipelineScheduleDeleteInputBuilder builder() {
        return new GitLabPipelineScheduleDeleteInputBuilder();
    }

    public static GitLabPipelineScheduleDeleteInputBuilder builder(final GitLabPipelineScheduleDeleteInput from) {
        return new GitLabPipelineScheduleDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineScheduleDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineScheduleDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineScheduleDeleteInput build() {
        return new GitLabPipelineScheduleDeleteInput(clientMutationId, id);
    }
}
