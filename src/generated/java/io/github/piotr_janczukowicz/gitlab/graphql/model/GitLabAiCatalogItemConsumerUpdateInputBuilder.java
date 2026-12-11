package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogItemConsumerUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String pinnedVersionPrefix;
    private String pinnedVersion;
    private String serviceAccountId;
    private List<String> triggerTypes;
    private List<GitLabAiCatalogItemConsumerVariableInput> variables;

    private GitLabAiCatalogItemConsumerUpdateInputBuilder() {}

    public static GitLabAiCatalogItemConsumerUpdateInputBuilder builder() {
        return new GitLabAiCatalogItemConsumerUpdateInputBuilder();
    }

    public static GitLabAiCatalogItemConsumerUpdateInputBuilder builder(final GitLabAiCatalogItemConsumerUpdateInput from) {
        return new GitLabAiCatalogItemConsumerUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .pinnedVersionPrefix(from.pinnedVersionPrefix())
                .pinnedVersion(from.pinnedVersion())
                .serviceAccountId(from.serviceAccountId())
                .triggerTypes(from.triggerTypes())
                .variables(from.variables());
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder pinnedVersionPrefix(final String pinnedVersionPrefix) {
        this.pinnedVersionPrefix = pinnedVersionPrefix;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder pinnedVersion(final String pinnedVersion) {
        this.pinnedVersion = pinnedVersion;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder serviceAccountId(final String serviceAccountId) {
        this.serviceAccountId = serviceAccountId;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder triggerTypes(final List<String> triggerTypes) {
        this.triggerTypes = triggerTypes;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInputBuilder variables(final List<GitLabAiCatalogItemConsumerVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabAiCatalogItemConsumerUpdateInput build() {
        return new GitLabAiCatalogItemConsumerUpdateInput(clientMutationId, id, pinnedVersionPrefix, pinnedVersion, serviceAccountId, triggerTypes, variables);
    }
}
