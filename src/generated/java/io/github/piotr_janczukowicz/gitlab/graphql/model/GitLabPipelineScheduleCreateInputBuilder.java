package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelineScheduleCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String description;
    private String cron;
    private String cronTimezone;
    private String ref;
    private Boolean active;
    private List<GitLabPipelineScheduleVariableInput> variables;
    private List<GitLabCiInputsInput> inputs;

    private GitLabPipelineScheduleCreateInputBuilder() {}

    public static GitLabPipelineScheduleCreateInputBuilder builder() {
        return new GitLabPipelineScheduleCreateInputBuilder();
    }

    public static GitLabPipelineScheduleCreateInputBuilder builder(final GitLabPipelineScheduleCreateInput from) {
        return new GitLabPipelineScheduleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .description(from.description())
                .cron(from.cron())
                .cronTimezone(from.cronTimezone())
                .ref(from.ref())
                .active(from.active())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabPipelineScheduleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder cron(final String cron) {
        this.cron = cron;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder cronTimezone(final String cronTimezone) {
        this.cronTimezone = cronTimezone;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder variables(final List<GitLabPipelineScheduleVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabPipelineScheduleCreateInputBuilder inputs(final List<GitLabCiInputsInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabPipelineScheduleCreateInput build() {
        return new GitLabPipelineScheduleCreateInput(clientMutationId, projectPath, description, cron, cronTimezone, ref, active, variables, inputs);
    }
}
