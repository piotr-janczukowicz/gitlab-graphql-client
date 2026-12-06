package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastScannerProfileDeleteInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String id;

    private GitLabDastScannerProfileDeleteInputBuilder() {}

    public static GitLabDastScannerProfileDeleteInputBuilder builder() {
        return new GitLabDastScannerProfileDeleteInputBuilder();
    }

    public static GitLabDastScannerProfileDeleteInputBuilder builder(final GitLabDastScannerProfileDeleteInput from) {
        return new GitLabDastScannerProfileDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .id(from.id());
    }

    public GitLabDastScannerProfileDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastScannerProfileDeleteInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastScannerProfileDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastScannerProfileDeleteInput build() {
        return new GitLabDastScannerProfileDeleteInput(clientMutationId, fullPath, id);
    }
}
