package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGenerateDescriptionInputBuilder {

    private String resourceId;
    private String content;
    private String descriptionTemplateName;

    private GitLabAiGenerateDescriptionInputBuilder() {}

    public static GitLabAiGenerateDescriptionInputBuilder builder() {
        return new GitLabAiGenerateDescriptionInputBuilder();
    }

    public static GitLabAiGenerateDescriptionInputBuilder builder(final GitLabAiGenerateDescriptionInput from) {
        return new GitLabAiGenerateDescriptionInputBuilder()
                .resourceId(from.resourceId())
                .content(from.content())
                .descriptionTemplateName(from.descriptionTemplateName());
    }

    public GitLabAiGenerateDescriptionInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabAiGenerateDescriptionInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabAiGenerateDescriptionInputBuilder descriptionTemplateName(final String descriptionTemplateName) {
        this.descriptionTemplateName = descriptionTemplateName;
        return this;
    }

    public GitLabAiGenerateDescriptionInput build() {
        return new GitLabAiGenerateDescriptionInput(resourceId, content, descriptionTemplateName);
    }
}
