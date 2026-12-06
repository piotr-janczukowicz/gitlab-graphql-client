package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRemoveProjectFromSecurityDashboardInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabRemoveProjectFromSecurityDashboardInputBuilder() {}

    public static GitLabRemoveProjectFromSecurityDashboardInputBuilder builder() {
        return new GitLabRemoveProjectFromSecurityDashboardInputBuilder();
    }

    public static GitLabRemoveProjectFromSecurityDashboardInputBuilder builder(final GitLabRemoveProjectFromSecurityDashboardInput from) {
        return new GitLabRemoveProjectFromSecurityDashboardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabRemoveProjectFromSecurityDashboardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRemoveProjectFromSecurityDashboardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabRemoveProjectFromSecurityDashboardInput build() {
        return new GitLabRemoveProjectFromSecurityDashboardInput(clientMutationId, id);
    }
}
