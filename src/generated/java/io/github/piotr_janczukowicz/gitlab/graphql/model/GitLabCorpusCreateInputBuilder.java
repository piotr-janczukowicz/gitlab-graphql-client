package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCorpusCreateInputBuilder {

    private String clientMutationId;
    private String packageId;
    private String fullPath;

    private GitLabCorpusCreateInputBuilder() {}

    public static GitLabCorpusCreateInputBuilder builder() {
        return new GitLabCorpusCreateInputBuilder();
    }

    public static GitLabCorpusCreateInputBuilder builder(final GitLabCorpusCreateInput from) {
        return new GitLabCorpusCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .packageId(from.packageId())
                .fullPath(from.fullPath());
    }

    public GitLabCorpusCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCorpusCreateInputBuilder packageId(final String packageId) {
        this.packageId = packageId;
        return this;
    }

    public GitLabCorpusCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCorpusCreateInput build() {
        return new GitLabCorpusCreateInput(clientMutationId, packageId, fullPath);
    }
}
