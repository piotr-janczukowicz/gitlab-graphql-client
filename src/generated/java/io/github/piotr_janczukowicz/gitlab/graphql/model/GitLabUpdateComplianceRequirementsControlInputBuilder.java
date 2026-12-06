package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateComplianceRequirementsControlInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabComplianceRequirementsControlInput params;

    private GitLabUpdateComplianceRequirementsControlInputBuilder() {}

    public static GitLabUpdateComplianceRequirementsControlInputBuilder builder() {
        return new GitLabUpdateComplianceRequirementsControlInputBuilder();
    }

    public static GitLabUpdateComplianceRequirementsControlInputBuilder builder(final GitLabUpdateComplianceRequirementsControlInput from) {
        return new GitLabUpdateComplianceRequirementsControlInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .params(from.params());
    }

    public GitLabUpdateComplianceRequirementsControlInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateComplianceRequirementsControlInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateComplianceRequirementsControlInputBuilder params(final GitLabComplianceRequirementsControlInput params) {
        this.params = params;
        return this;
    }

    public GitLabUpdateComplianceRequirementsControlInput build() {
        return new GitLabUpdateComplianceRequirementsControlInput(clientMutationId, id, params);
    }
}
