package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelVersionCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String modelId;
    private String version;
    private String description;
    private String candidateId;

    private GitLabMlModelVersionCreateInputBuilder() {}

    public static GitLabMlModelVersionCreateInputBuilder builder() {
        return new GitLabMlModelVersionCreateInputBuilder();
    }

    public static GitLabMlModelVersionCreateInputBuilder builder(final GitLabMlModelVersionCreateInput from) {
        return new GitLabMlModelVersionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .modelId(from.modelId())
                .version(from.version())
                .description(from.description())
                .candidateId(from.candidateId());
    }

    public GitLabMlModelVersionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelVersionCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMlModelVersionCreateInputBuilder modelId(final String modelId) {
        this.modelId = modelId;
        return this;
    }

    public GitLabMlModelVersionCreateInputBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabMlModelVersionCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMlModelVersionCreateInputBuilder candidateId(final String candidateId) {
        this.candidateId = candidateId;
        return this;
    }

    public GitLabMlModelVersionCreateInput build() {
        return new GitLabMlModelVersionCreateInput(clientMutationId, projectPath, modelId, version, description, candidateId);
    }
}
