package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallRotationDestroyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String scheduleIid;
    private String id;

    private GitLabOncallRotationDestroyInputBuilder() {}

    public static GitLabOncallRotationDestroyInputBuilder builder() {
        return new GitLabOncallRotationDestroyInputBuilder();
    }

    public static GitLabOncallRotationDestroyInputBuilder builder(final GitLabOncallRotationDestroyInput from) {
        return new GitLabOncallRotationDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .scheduleIid(from.scheduleIid())
                .id(from.id());
    }

    public GitLabOncallRotationDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOncallRotationDestroyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabOncallRotationDestroyInputBuilder scheduleIid(final String scheduleIid) {
        this.scheduleIid = scheduleIid;
        return this;
    }

    public GitLabOncallRotationDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOncallRotationDestroyInput build() {
        return new GitLabOncallRotationDestroyInput(clientMutationId, projectPath, scheduleIid, id);
    }
}
