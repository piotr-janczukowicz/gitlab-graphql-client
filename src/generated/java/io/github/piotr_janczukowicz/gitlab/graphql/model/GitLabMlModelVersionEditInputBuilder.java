package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelVersionEditInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String modelId;
    private String version;
    private String description;

    private GitLabMlModelVersionEditInputBuilder() {}

    public static GitLabMlModelVersionEditInputBuilder builder() {
        return new GitLabMlModelVersionEditInputBuilder();
    }

    public static GitLabMlModelVersionEditInputBuilder builder(final GitLabMlModelVersionEditInput from) {
        return new GitLabMlModelVersionEditInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .modelId(from.modelId())
                .version(from.version())
                .description(from.description());
    }

    public GitLabMlModelVersionEditInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelVersionEditInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMlModelVersionEditInputBuilder modelId(final String modelId) {
        this.modelId = modelId;
        return this;
    }

    public GitLabMlModelVersionEditInputBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabMlModelVersionEditInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMlModelVersionEditInput build() {
        return new GitLabMlModelVersionEditInput(clientMutationId, projectPath, modelId, version, description);
    }
}
