package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallScheduleUpdateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String name;
    private String description;
    private String timezone;

    private GitLabOncallScheduleUpdateInputBuilder() {}

    public static GitLabOncallScheduleUpdateInputBuilder builder() {
        return new GitLabOncallScheduleUpdateInputBuilder();
    }

    public static GitLabOncallScheduleUpdateInputBuilder builder(final GitLabOncallScheduleUpdateInput from) {
        return new GitLabOncallScheduleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .name(from.name())
                .description(from.description())
                .timezone(from.timezone());
    }

    public GitLabOncallScheduleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOncallScheduleUpdateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabOncallScheduleUpdateInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabOncallScheduleUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOncallScheduleUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOncallScheduleUpdateInputBuilder timezone(final String timezone) {
        this.timezone = timezone;
        return this;
    }

    public GitLabOncallScheduleUpdateInput build() {
        return new GitLabOncallScheduleUpdateInput(clientMutationId, projectPath, iid, name, description, timezone);
    }
}
