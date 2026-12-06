package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiFlowScheduleCreateInputBuilder {

    private String clientMutationId;
    private String flowTriggerId;
    private String description;
    private String cron;
    private String cronTimezone;
    private Boolean active;

    private GitLabAiFlowScheduleCreateInputBuilder() {}

    public static GitLabAiFlowScheduleCreateInputBuilder builder() {
        return new GitLabAiFlowScheduleCreateInputBuilder();
    }

    public static GitLabAiFlowScheduleCreateInputBuilder builder(final GitLabAiFlowScheduleCreateInput from) {
        return new GitLabAiFlowScheduleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .flowTriggerId(from.flowTriggerId())
                .description(from.description())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .active(from.active());
    }

    public GitLabAiFlowScheduleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFlowScheduleCreateInputBuilder flowTriggerId(final String flowTriggerId) {
        this.flowTriggerId = flowTriggerId;
        return this;
    }

    public GitLabAiFlowScheduleCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiFlowScheduleCreateInputBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabAiFlowScheduleCreateInputBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabAiFlowScheduleCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAiFlowScheduleCreateInput build() {
        return new GitLabAiFlowScheduleCreateInput(clientMutationId, flowTriggerId, description, cron, cronTimezone, active);
    }
}
