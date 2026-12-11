package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileRunInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabSecurityScanProfileRunInputBuilder() {}

    public static GitLabSecurityScanProfileRunInputBuilder builder() {
        return new GitLabSecurityScanProfileRunInputBuilder();
    }

    public static GitLabSecurityScanProfileRunInputBuilder builder(final GitLabSecurityScanProfileRunInput from) {
        return new GitLabSecurityScanProfileRunInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabSecurityScanProfileRunInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityScanProfileRunInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityScanProfileRunInput build() {
        return new GitLabSecurityScanProfileRunInput(clientMutationId, projectPath);
    }
}
