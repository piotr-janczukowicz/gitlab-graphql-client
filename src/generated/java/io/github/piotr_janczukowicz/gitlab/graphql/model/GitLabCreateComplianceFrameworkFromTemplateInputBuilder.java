package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateComplianceFrameworkFromTemplateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String templateId;
    private String name;
    private String description;
    private String color;
    private Boolean isDefault;

    private GitLabCreateComplianceFrameworkFromTemplateInputBuilder() {}

    public static GitLabCreateComplianceFrameworkFromTemplateInputBuilder builder() {
        return new GitLabCreateComplianceFrameworkFromTemplateInputBuilder();
    }

    public static GitLabCreateComplianceFrameworkFromTemplateInputBuilder builder(final GitLabCreateComplianceFrameworkFromTemplateInput from) {
        return new GitLabCreateComplianceFrameworkFromTemplateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .templateId(from.templateId())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .isDefault(from.isDefault());
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder templateId(final String templateId) {
        this.templateId = templateId;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInputBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitLabCreateComplianceFrameworkFromTemplateInput build() {
        return new GitLabCreateComplianceFrameworkFromTemplateInput(clientMutationId, namespacePath, templateId, name, description, color, isDefault);
    }
}
