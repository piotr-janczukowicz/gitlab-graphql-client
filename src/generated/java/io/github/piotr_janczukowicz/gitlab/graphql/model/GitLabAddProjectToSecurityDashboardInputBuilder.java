package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddProjectToSecurityDashboardInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAddProjectToSecurityDashboardInputBuilder() {}

    public static GitLabAddProjectToSecurityDashboardInputBuilder builder() {
        return new GitLabAddProjectToSecurityDashboardInputBuilder();
    }

    public static GitLabAddProjectToSecurityDashboardInputBuilder builder(final GitLabAddProjectToSecurityDashboardInput from) {
        return new GitLabAddProjectToSecurityDashboardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAddProjectToSecurityDashboardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAddProjectToSecurityDashboardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAddProjectToSecurityDashboardInput build() {
        return new GitLabAddProjectToSecurityDashboardInput(clientMutationId, id);
    }
}
