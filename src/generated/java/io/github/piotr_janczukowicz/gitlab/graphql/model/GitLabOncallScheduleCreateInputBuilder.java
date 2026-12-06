package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallScheduleCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String description;
    private String timezone;

    private GitLabOncallScheduleCreateInputBuilder() {}

    public static GitLabOncallScheduleCreateInputBuilder builder() {
        return new GitLabOncallScheduleCreateInputBuilder();
    }

    public static GitLabOncallScheduleCreateInputBuilder builder(final GitLabOncallScheduleCreateInput from) {
        return new GitLabOncallScheduleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .description(from.description())
                .timezone(from.timezone());
    }

    public GitLabOncallScheduleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOncallScheduleCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabOncallScheduleCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOncallScheduleCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOncallScheduleCreateInputBuilder timezone(final String timezone) {
        this.timezone = timezone;
        return this;
    }

    public GitLabOncallScheduleCreateInput build() {
        return new GitLabOncallScheduleCreateInput(clientMutationId, projectPath, name, description, timezone);
    }
}
