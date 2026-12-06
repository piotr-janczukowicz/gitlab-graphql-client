package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSetLockedInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String filePath;
    private Boolean lock;

    private GitLabProjectSetLockedInputBuilder() {}

    public static GitLabProjectSetLockedInputBuilder builder() {
        return new GitLabProjectSetLockedInputBuilder();
    }

    public static GitLabProjectSetLockedInputBuilder builder(final GitLabProjectSetLockedInput from) {
        return new GitLabProjectSetLockedInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .filePath(from.filePath())
                .lock(from.lock());
    }

    public GitLabProjectSetLockedInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSetLockedInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSetLockedInputBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectSetLockedInputBuilder lock(final Boolean lock) {
        this.lock = lock;
        return this;
    }

    public GitLabProjectSetLockedInput build() {
        return new GitLabProjectSetLockedInput(clientMutationId, projectPath, filePath, lock);
    }
}
