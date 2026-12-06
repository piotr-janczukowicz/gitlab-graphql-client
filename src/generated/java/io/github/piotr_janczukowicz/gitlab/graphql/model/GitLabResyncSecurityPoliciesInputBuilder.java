package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabResyncSecurityPoliciesInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private GitLabRelationshipType relationship;

    private GitLabResyncSecurityPoliciesInputBuilder() {}

    public static GitLabResyncSecurityPoliciesInputBuilder builder() {
        return new GitLabResyncSecurityPoliciesInputBuilder();
    }

    public static GitLabResyncSecurityPoliciesInputBuilder builder(final GitLabResyncSecurityPoliciesInput from) {
        return new GitLabResyncSecurityPoliciesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .relationship(from.relationship());
    }

    public GitLabResyncSecurityPoliciesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabResyncSecurityPoliciesInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabResyncSecurityPoliciesInputBuilder relationship(final GitLabRelationshipType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabResyncSecurityPoliciesInput build() {
        return new GitLabResyncSecurityPoliciesInput(clientMutationId, fullPath, relationship);
    }
}
