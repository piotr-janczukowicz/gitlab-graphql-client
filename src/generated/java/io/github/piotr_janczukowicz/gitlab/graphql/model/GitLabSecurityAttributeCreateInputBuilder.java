package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityAttributeCreateInputBuilder {

    private String clientMutationId;
    private List<GitLabSecurityAttributeInput> attributes;
    private String categoryId;
    private String namespaceId;

    private GitLabSecurityAttributeCreateInputBuilder() {}

    public static GitLabSecurityAttributeCreateInputBuilder builder() {
        return new GitLabSecurityAttributeCreateInputBuilder();
    }

    public static GitLabSecurityAttributeCreateInputBuilder builder(final GitLabSecurityAttributeCreateInput from) {
        return new GitLabSecurityAttributeCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .attributes(from.attributes())
                .categoryId(from.categoryId())
                .namespaceId(from.namespaceId());
    }

    public GitLabSecurityAttributeCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityAttributeCreateInputBuilder attributes(final List<GitLabSecurityAttributeInput> attributes) {
        this.attributes = attributes;
        return this;
    }

    public GitLabSecurityAttributeCreateInputBuilder categoryId(final String categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public GitLabSecurityAttributeCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabSecurityAttributeCreateInput build() {
        return new GitLabSecurityAttributeCreateInput(clientMutationId, attributes, categoryId, namespaceId);
    }
}
