package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogItemConsumerCreateInputBuilder {

    private String clientMutationId;
    private String itemId;
    private GitLabItemConsumerTargetInput target;
    private List<String> triggerTypes;
    private GitLabJson triggerFilter;
    private GitLabAiCatalogTriggerConditionsInput triggerConditions;
    private GitLabJson triggerGoals;
    private String parentItemConsumerId;
    private GitLabAiCatalogItemConsumerKind consumerKind;
    private Boolean replaceExistingDirectConfigurations;
    private String pinnedVersion;

    private GitLabAiCatalogItemConsumerCreateInputBuilder() {}

    public static GitLabAiCatalogItemConsumerCreateInputBuilder builder() {
        return new GitLabAiCatalogItemConsumerCreateInputBuilder();
    }

    public static GitLabAiCatalogItemConsumerCreateInputBuilder builder(final GitLabAiCatalogItemConsumerCreateInput from) {
        return new GitLabAiCatalogItemConsumerCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .target(from.target())
                .triggerTypes(from.triggerTypes())
                .triggerFilter(from.triggerFilter())
                .triggerConditions(from.triggerConditions())
                .triggerGoals(from.triggerGoals())
                .parentItemConsumerId(from.parentItemConsumerId())
                .consumerKind(from.consumerKind())
                .replaceExistingDirectConfigurations(from.replaceExistingDirectConfigurations())
                .pinnedVersion(from.pinnedVersion());
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder target(final GitLabItemConsumerTargetInput target) {
        this.target = target;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder triggerTypes(final List<String> triggerTypes) {
        this.triggerTypes = triggerTypes;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder triggerFilter(final GitLabJson triggerFilter) {
        this.triggerFilter = triggerFilter;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder triggerConditions(final GitLabAiCatalogTriggerConditionsInput triggerConditions) {
        this.triggerConditions = triggerConditions;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder triggerGoals(final GitLabJson triggerGoals) {
        this.triggerGoals = triggerGoals;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder parentItemConsumerId(final String parentItemConsumerId) {
        this.parentItemConsumerId = parentItemConsumerId;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder consumerKind(final GitLabAiCatalogItemConsumerKind consumerKind) {
        this.consumerKind = consumerKind;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder replaceExistingDirectConfigurations(final Boolean replaceExistingDirectConfigurations) {
        this.replaceExistingDirectConfigurations = replaceExistingDirectConfigurations;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInputBuilder pinnedVersion(final String pinnedVersion) {
        this.pinnedVersion = pinnedVersion;
        return this;
    }

    public GitLabAiCatalogItemConsumerCreateInput build() {
        return new GitLabAiCatalogItemConsumerCreateInput(clientMutationId, itemId, target, triggerTypes, triggerFilter, triggerConditions, triggerGoals, parentItemConsumerId, consumerKind, replaceExistingDirectConfigurations, pinnedVersion);
    }
}
