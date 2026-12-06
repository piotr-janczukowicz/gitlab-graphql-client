package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelEditInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Integer modelId;
    private String name;
    private String description;

    private GitLabMlModelEditInputBuilder() {}

    public static GitLabMlModelEditInputBuilder builder() {
        return new GitLabMlModelEditInputBuilder();
    }

    public static GitLabMlModelEditInputBuilder builder(final GitLabMlModelEditInput from) {
        return new GitLabMlModelEditInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .modelId(from.modelId())
                .name(from.name())
                .description(from.description());
    }

    public GitLabMlModelEditInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelEditInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMlModelEditInputBuilder modelId(final Integer modelId) {
        this.modelId = modelId;
        return this;
    }

    public GitLabMlModelEditInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMlModelEditInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMlModelEditInput build() {
        return new GitLabMlModelEditInput(clientMutationId, projectPath, modelId, name, description);
    }
}
