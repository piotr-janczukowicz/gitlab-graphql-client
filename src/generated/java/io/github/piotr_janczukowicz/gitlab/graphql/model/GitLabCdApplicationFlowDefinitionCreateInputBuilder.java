package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdApplicationFlowDefinitionCreateInputBuilder {

    private String clientMutationId;
    private String applicationId;
    private String definition;

    private GitLabCdApplicationFlowDefinitionCreateInputBuilder() {}

    public static GitLabCdApplicationFlowDefinitionCreateInputBuilder builder() {
        return new GitLabCdApplicationFlowDefinitionCreateInputBuilder();
    }

    public static GitLabCdApplicationFlowDefinitionCreateInputBuilder builder(final GitLabCdApplicationFlowDefinitionCreateInput from) {
        return new GitLabCdApplicationFlowDefinitionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .applicationId(from.applicationId())
                .definition(from.definition());
    }

    public GitLabCdApplicationFlowDefinitionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdApplicationFlowDefinitionCreateInputBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabCdApplicationFlowDefinitionCreateInputBuilder definition(final String definition) {
        this.definition = definition;
        return this;
    }

    public GitLabCdApplicationFlowDefinitionCreateInput build() {
        return new GitLabCdApplicationFlowDefinitionCreateInput(clientMutationId, applicationId, definition);
    }
}
