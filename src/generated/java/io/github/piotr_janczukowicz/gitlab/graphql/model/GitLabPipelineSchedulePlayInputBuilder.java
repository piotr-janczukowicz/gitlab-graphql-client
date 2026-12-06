package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineSchedulePlayInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineSchedulePlayInputBuilder() {}

    public static GitLabPipelineSchedulePlayInputBuilder builder() {
        return new GitLabPipelineSchedulePlayInputBuilder();
    }

    public static GitLabPipelineSchedulePlayInputBuilder builder(final GitLabPipelineSchedulePlayInput from) {
        return new GitLabPipelineSchedulePlayInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineSchedulePlayInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineSchedulePlayInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineSchedulePlayInput build() {
        return new GitLabPipelineSchedulePlayInput(clientMutationId, id);
    }
}
