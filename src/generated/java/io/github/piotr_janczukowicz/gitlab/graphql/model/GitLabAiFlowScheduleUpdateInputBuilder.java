package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiFlowScheduleUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;
    private String cron;
    private String cronTimezone;
    private Boolean active;

    private GitLabAiFlowScheduleUpdateInputBuilder() {}

    public static GitLabAiFlowScheduleUpdateInputBuilder builder() {
        return new GitLabAiFlowScheduleUpdateInputBuilder();
    }

    public static GitLabAiFlowScheduleUpdateInputBuilder builder(final GitLabAiFlowScheduleUpdateInput from) {
        return new GitLabAiFlowScheduleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .active(from.active());
    }

    public GitLabAiFlowScheduleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFlowScheduleUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiFlowScheduleUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiFlowScheduleUpdateInputBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabAiFlowScheduleUpdateInputBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabAiFlowScheduleUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAiFlowScheduleUpdateInput build() {
        return new GitLabAiFlowScheduleUpdateInput(clientMutationId, id, description, cron, cronTimezone, active);
    }
}
