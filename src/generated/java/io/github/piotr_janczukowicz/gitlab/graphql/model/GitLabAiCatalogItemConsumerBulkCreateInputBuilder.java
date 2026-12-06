package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogItemConsumerBulkCreateInputBuilder {

    private String clientMutationId;
    private String itemId;
    private List<String> projectIds;
    private List<String> triggerTypes;
    private GitLabJson triggerFilter;
    private GitLabAiCatalogTriggerConditionsInput triggerConditions;
    private GitLabJson triggerGoals;
    private String pinnedVersion;

    private GitLabAiCatalogItemConsumerBulkCreateInputBuilder() {}

    public static GitLabAiCatalogItemConsumerBulkCreateInputBuilder builder() {
        return new GitLabAiCatalogItemConsumerBulkCreateInputBuilder();
    }

    public static GitLabAiCatalogItemConsumerBulkCreateInputBuilder builder(final GitLabAiCatalogItemConsumerBulkCreateInput from) {
        return new GitLabAiCatalogItemConsumerBulkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .projectIds(from.projectIds())
                .triggerTypes(from.triggerTypes())
                .triggerFilter(from.triggerFilter())
                .triggerConditions(from.triggerConditions())
                .triggerGoals(from.triggerGoals())
                .pinnedVersion(from.pinnedVersion());
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder triggerTypes(final List<String> triggerTypes) {
        this.triggerTypes = triggerTypes;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder triggerFilter(final GitLabJson triggerFilter) {
        this.triggerFilter = triggerFilter;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder triggerConditions(final GitLabAiCatalogTriggerConditionsInput triggerConditions) {
        this.triggerConditions = triggerConditions;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder triggerGoals(final GitLabJson triggerGoals) {
        this.triggerGoals = triggerGoals;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInputBuilder pinnedVersion(final String pinnedVersion) {
        this.pinnedVersion = pinnedVersion;
        return this;
    }

    public GitLabAiCatalogItemConsumerBulkCreateInput build() {
        return new GitLabAiCatalogItemConsumerBulkCreateInput(clientMutationId, itemId, projectIds, triggerTypes, triggerFilter, triggerConditions, triggerGoals, pinnedVersion);
    }
}
