package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabComplianceFrameworkInputBuilder {

    private String name;
    private String description;
    private String color;
    private Boolean isDefault;
    private String pipelineConfigurationFullPath;
    private GitLabComplianceFrameworkProjectInput projects;

    private GitLabComplianceFrameworkInputBuilder() {}

    public static GitLabComplianceFrameworkInputBuilder builder() {
        return new GitLabComplianceFrameworkInputBuilder();
    }

    public static GitLabComplianceFrameworkInputBuilder builder(final GitLabComplianceFrameworkInput from) {
        return new GitLabComplianceFrameworkInputBuilder()
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault())
                .pipelineConfigurationFullPath(from.pipelineConfigurationFullPath())
                .projects(from.projects());
    }

    public GitLabComplianceFrameworkInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabComplianceFrameworkInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabComplianceFrameworkInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabComplianceFrameworkInputBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitLabComplianceFrameworkInputBuilder pipelineConfigurationFullPath(final String pipelineConfigurationFullPath) {
        this.pipelineConfigurationFullPath = pipelineConfigurationFullPath;
        return this;
    }

    public GitLabComplianceFrameworkInputBuilder projects(final GitLabComplianceFrameworkProjectInput projects) {
        this.projects = projects;
        return this;
    }

    public GitLabComplianceFrameworkInput build() {
        return new GitLabComplianceFrameworkInput(name, description, color, isDefault, pipelineConfigurationFullPath, projects);
    }
}
