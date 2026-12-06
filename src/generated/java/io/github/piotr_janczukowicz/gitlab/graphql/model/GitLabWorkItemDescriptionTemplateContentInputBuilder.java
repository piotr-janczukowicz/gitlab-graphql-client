package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.math.BigInteger;

@Generated
public final class GitLabWorkItemDescriptionTemplateContentInputBuilder {

    private String fromNamespace;
    private String name;
    private BigInteger projectId;

    private GitLabWorkItemDescriptionTemplateContentInputBuilder() {}

    public static GitLabWorkItemDescriptionTemplateContentInputBuilder builder() {
        return new GitLabWorkItemDescriptionTemplateContentInputBuilder();
    }

    public static GitLabWorkItemDescriptionTemplateContentInputBuilder builder(final GitLabWorkItemDescriptionTemplateContentInput from) {
        return new GitLabWorkItemDescriptionTemplateContentInputBuilder()
                .fromNamespace(from.fromNamespace())
                .name(from.name())
                .projectId(from.projectId());
    }

    public GitLabWorkItemDescriptionTemplateContentInputBuilder fromNamespace(final String fromNamespace) {
        this.fromNamespace = fromNamespace;
        return this;
    }

    public GitLabWorkItemDescriptionTemplateContentInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemDescriptionTemplateContentInputBuilder projectId(final BigInteger projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWorkItemDescriptionTemplateContentInput build() {
        return new GitLabWorkItemDescriptionTemplateContentInput(fromNamespace, name, projectId);
    }
}
