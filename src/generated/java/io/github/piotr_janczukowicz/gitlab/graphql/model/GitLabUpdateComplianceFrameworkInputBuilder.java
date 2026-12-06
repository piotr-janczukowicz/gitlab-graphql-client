package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateComplianceFrameworkInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabComplianceFrameworkInput params;

    private GitLabUpdateComplianceFrameworkInputBuilder() {}

    public static GitLabUpdateComplianceFrameworkInputBuilder builder() {
        return new GitLabUpdateComplianceFrameworkInputBuilder();
    }

    public static GitLabUpdateComplianceFrameworkInputBuilder builder(final GitLabUpdateComplianceFrameworkInput from) {
        return new GitLabUpdateComplianceFrameworkInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .params(from.params());
    }

    public GitLabUpdateComplianceFrameworkInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateComplianceFrameworkInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateComplianceFrameworkInputBuilder params(final GitLabComplianceFrameworkInput params) {
        this.params = params;
        return this;
    }

    public GitLabUpdateComplianceFrameworkInput build() {
        return new GitLabUpdateComplianceFrameworkInput(clientMutationId, id, params);
    }
}
