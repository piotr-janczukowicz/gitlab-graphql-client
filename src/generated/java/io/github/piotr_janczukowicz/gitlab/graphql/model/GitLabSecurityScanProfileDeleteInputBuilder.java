package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabSecurityScanProfileDeleteInputBuilder() {}

    public static GitLabSecurityScanProfileDeleteInputBuilder builder() {
        return new GitLabSecurityScanProfileDeleteInputBuilder();
    }

    public static GitLabSecurityScanProfileDeleteInputBuilder builder(final GitLabSecurityScanProfileDeleteInput from) {
        return new GitLabSecurityScanProfileDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabSecurityScanProfileDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityScanProfileDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSecurityScanProfileDeleteInput build() {
        return new GitLabSecurityScanProfileDeleteInput(clientMutationId, id);
    }
}
