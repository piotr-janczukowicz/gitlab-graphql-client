package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAiCatalogConfiguredItemsFilterBuilder {

    private String groupId;
    private Boolean includeInherited;
    private Boolean includeFoundationalConsumers;
    private String itemId;
    private String projectId;
    private String configurableForProjectId;
    private String foundationalFlowReference;
    private GitLabAiCatalogItemType itemType;
    private List<GitLabAiCatalogItemType> itemTypes;
    private GitLabAiCatalogConfiguredItemsSort sort;

    private GitLabQueryAiCatalogConfiguredItemsFilterBuilder() {}

    public static GitLabQueryAiCatalogConfiguredItemsFilterBuilder builder() {
        return new GitLabQueryAiCatalogConfiguredItemsFilterBuilder();
    }

    public static GitLabQueryAiCatalogConfiguredItemsFilterBuilder builder(final GitLabQueryAiCatalogConfiguredItemsFilter from) {
        return new GitLabQueryAiCatalogConfiguredItemsFilterBuilder()
                .groupId(from.groupId())
                .includeInherited(from.includeInherited())
                .includeFoundationalConsumers(from.includeFoundationalConsumers())
                .itemId(from.itemId())
                .projectId(from.projectId())
                .configurableForProjectId(from.configurableForProjectId())
                .foundationalFlowReference(from.foundationalFlowReference())
                .itemType(from.itemType())
                .itemTypes(from.itemTypes())
                .sort(from.sort());
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder includeInherited(final Boolean includeInherited) {
        this.includeInherited = includeInherited;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder includeFoundationalConsumers(final Boolean includeFoundationalConsumers) {
        this.includeFoundationalConsumers = includeFoundationalConsumers;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder configurableForProjectId(final String configurableForProjectId) {
        this.configurableForProjectId = configurableForProjectId;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder foundationalFlowReference(final String foundationalFlowReference) {
        this.foundationalFlowReference = foundationalFlowReference;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder itemType(final GitLabAiCatalogItemType itemType) {
        this.itemType = itemType;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder itemTypes(final List<GitLabAiCatalogItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilterBuilder sort(final GitLabAiCatalogConfiguredItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAiCatalogConfiguredItemsFilter build() {
        return new GitLabQueryAiCatalogConfiguredItemsFilter(groupId, includeInherited, includeFoundationalConsumers, itemId, projectId, configurableForProjectId, foundationalFlowReference, itemType, itemTypes, sort);
    }
}
