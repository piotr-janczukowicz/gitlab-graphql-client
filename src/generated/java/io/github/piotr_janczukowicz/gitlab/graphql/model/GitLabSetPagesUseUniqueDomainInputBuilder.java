package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetPagesUseUniqueDomainInputBuilder {

    private String clientMutationId;
    private Boolean value;
    private String projectPath;

    private GitLabSetPagesUseUniqueDomainInputBuilder() {}

    public static GitLabSetPagesUseUniqueDomainInputBuilder builder() {
        return new GitLabSetPagesUseUniqueDomainInputBuilder();
    }

    public static GitLabSetPagesUseUniqueDomainInputBuilder builder(final GitLabSetPagesUseUniqueDomainInput from) {
        return new GitLabSetPagesUseUniqueDomainInputBuilder()
                .clientMutationId(from.clientMutationId())
                .value(from.value())
                .projectPath(from.projectPath());
    }

    public GitLabSetPagesUseUniqueDomainInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetPagesUseUniqueDomainInputBuilder value(final Boolean value) {
        this.value = value;
        return this;
    }

    public GitLabSetPagesUseUniqueDomainInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSetPagesUseUniqueDomainInput build() {
        return new GitLabSetPagesUseUniqueDomainInput(clientMutationId, value, projectPath);
    }
}
