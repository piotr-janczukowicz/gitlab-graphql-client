package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallScheduleDestroyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;

    private GitLabOncallScheduleDestroyInputBuilder() {}

    public static GitLabOncallScheduleDestroyInputBuilder builder() {
        return new GitLabOncallScheduleDestroyInputBuilder();
    }

    public static GitLabOncallScheduleDestroyInputBuilder builder(final GitLabOncallScheduleDestroyInput from) {
        return new GitLabOncallScheduleDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabOncallScheduleDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOncallScheduleDestroyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabOncallScheduleDestroyInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabOncallScheduleDestroyInput build() {
        return new GitLabOncallScheduleDestroyInput(clientMutationId, projectPath, iid);
    }
}
