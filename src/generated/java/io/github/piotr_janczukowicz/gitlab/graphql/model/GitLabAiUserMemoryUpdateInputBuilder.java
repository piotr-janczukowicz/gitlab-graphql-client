package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabAiUserMemoryUpdateInputBuilder {

    private String clientMutationId;
    private String namespaceId;
    private String organizationId;
    private OptionalNull<String> content;
    private OptionalNull<String> version;

    private GitLabAiUserMemoryUpdateInputBuilder() {}

    public static GitLabAiUserMemoryUpdateInputBuilder builder() {
        return new GitLabAiUserMemoryUpdateInputBuilder();
    }

    public static GitLabAiUserMemoryUpdateInputBuilder builder(final GitLabAiUserMemoryUpdateInput from) {
        return new GitLabAiUserMemoryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId())
                .organizationId(from.organizationId())
                .content(from.content())
                .version(from.version());
    }

    public GitLabAiUserMemoryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiUserMemoryUpdateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiUserMemoryUpdateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabAiUserMemoryUpdateInputBuilder content(final OptionalNull<String> content) {
        this.content = content;
        return this;
    }

    public GitLabAiUserMemoryUpdateInputBuilder version(final OptionalNull<String> version) {
        this.version = version;
        return this;
    }

    public GitLabAiUserMemoryUpdateInput build() {
        return new GitLabAiUserMemoryUpdateInput(clientMutationId, namespaceId, organizationId, content, version);
    }
}
