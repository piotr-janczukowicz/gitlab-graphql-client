package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineScheduleVariableInputBuilder {

    private String id;
    private String key;
    private String value;
    private GitLabCiVariableType variableType;
    private Boolean destroy;

    private GitLabPipelineScheduleVariableInputBuilder() {}

    public static GitLabPipelineScheduleVariableInputBuilder builder() {
        return new GitLabPipelineScheduleVariableInputBuilder();
    }

    public static GitLabPipelineScheduleVariableInputBuilder builder(final GitLabPipelineScheduleVariableInput from) {
        return new GitLabPipelineScheduleVariableInputBuilder()
                .id(from.id())
                .key(from.key())
                .value(from.value())
                .variableType(from.variableType())
                .destroy(from.destroy());
    }

    public GitLabPipelineScheduleVariableInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineScheduleVariableInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabPipelineScheduleVariableInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabPipelineScheduleVariableInputBuilder variableType(final GitLabCiVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabPipelineScheduleVariableInputBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabPipelineScheduleVariableInput build() {
        return new GitLabPipelineScheduleVariableInput(id, key, value, variableType, destroy);
    }
}
