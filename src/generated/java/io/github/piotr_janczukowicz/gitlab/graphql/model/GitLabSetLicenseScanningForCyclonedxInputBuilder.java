package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetLicenseScanningForCyclonedxInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Boolean enable;

    private GitLabSetLicenseScanningForCyclonedxInputBuilder() {}

    public static GitLabSetLicenseScanningForCyclonedxInputBuilder builder() {
        return new GitLabSetLicenseScanningForCyclonedxInputBuilder();
    }

    public static GitLabSetLicenseScanningForCyclonedxInputBuilder builder(final GitLabSetLicenseScanningForCyclonedxInput from) {
        return new GitLabSetLicenseScanningForCyclonedxInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .enable(from.enable());
    }

    public GitLabSetLicenseScanningForCyclonedxInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetLicenseScanningForCyclonedxInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSetLicenseScanningForCyclonedxInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetLicenseScanningForCyclonedxInput build() {
        return new GitLabSetLicenseScanningForCyclonedxInput(clientMutationId, projectPath, enable);
    }
}
