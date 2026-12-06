package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastSiteProfileDeleteInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String id;

    private GitLabDastSiteProfileDeleteInputBuilder() {}

    public static GitLabDastSiteProfileDeleteInputBuilder builder() {
        return new GitLabDastSiteProfileDeleteInputBuilder();
    }

    public static GitLabDastSiteProfileDeleteInputBuilder builder(final GitLabDastSiteProfileDeleteInput from) {
        return new GitLabDastSiteProfileDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .id(from.id());
    }

    public GitLabDastSiteProfileDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastSiteProfileDeleteInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastSiteProfileDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastSiteProfileDeleteInput build() {
        return new GitLabDastSiteProfileDeleteInput(clientMutationId, fullPath, id);
    }
}
