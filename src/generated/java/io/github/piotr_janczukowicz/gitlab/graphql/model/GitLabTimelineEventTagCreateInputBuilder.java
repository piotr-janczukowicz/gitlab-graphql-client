package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTimelineEventTagCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;

    private GitLabTimelineEventTagCreateInputBuilder() {}

    public static GitLabTimelineEventTagCreateInputBuilder builder() {
        return new GitLabTimelineEventTagCreateInputBuilder();
    }

    public static GitLabTimelineEventTagCreateInputBuilder builder(final GitLabTimelineEventTagCreateInput from) {
        return new GitLabTimelineEventTagCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name());
    }

    public GitLabTimelineEventTagCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelineEventTagCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabTimelineEventTagCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTimelineEventTagCreateInput build() {
        return new GitLabTimelineEventTagCreateInput(clientMutationId, projectPath, name);
    }
}
