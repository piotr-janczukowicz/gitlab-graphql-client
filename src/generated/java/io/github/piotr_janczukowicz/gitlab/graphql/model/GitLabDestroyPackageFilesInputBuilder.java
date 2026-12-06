package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDestroyPackageFilesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private List<String> ids;

    private GitLabDestroyPackageFilesInputBuilder() {}

    public static GitLabDestroyPackageFilesInputBuilder builder() {
        return new GitLabDestroyPackageFilesInputBuilder();
    }

    public static GitLabDestroyPackageFilesInputBuilder builder(final GitLabDestroyPackageFilesInput from) {
        return new GitLabDestroyPackageFilesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .ids(from.ids());
    }

    public GitLabDestroyPackageFilesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyPackageFilesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabDestroyPackageFilesInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabDestroyPackageFilesInput build() {
        return new GitLabDestroyPackageFilesInput(clientMutationId, projectPath, ids);
    }
}
