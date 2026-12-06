package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelineScheduleUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;
    private String cron;
    private String cronTimezone;
    private String ref;
    private Boolean active;
    private List<GitLabPipelineScheduleVariableInput> variables;
    private List<GitLabCiInputsInput> inputs;

    private GitLabPipelineScheduleUpdateInputBuilder() {}

    public static GitLabPipelineScheduleUpdateInputBuilder builder() {
        return new GitLabPipelineScheduleUpdateInputBuilder();
    }

    public static GitLabPipelineScheduleUpdateInputBuilder builder(final GitLabPipelineScheduleUpdateInput from) {
        return new GitLabPipelineScheduleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .ref(from.ref())
                .active(from.active())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabPipelineScheduleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder variables(final List<GitLabPipelineScheduleVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabPipelineScheduleUpdateInputBuilder inputs(final List<GitLabCiInputsInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabPipelineScheduleUpdateInput build() {
        return new GitLabPipelineScheduleUpdateInput(clientMutationId, id, description, cron, cronTimezone, ref, active, variables, inputs);
    }
}
