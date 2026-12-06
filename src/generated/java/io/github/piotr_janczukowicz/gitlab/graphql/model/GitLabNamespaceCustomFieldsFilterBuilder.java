package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceCustomFieldsFilterBuilder {

    private Boolean active;
    private GitLabCustomFieldType fieldType;
    private String search;
    private String workItemTypeId;

    private GitLabNamespaceCustomFieldsFilterBuilder() {}

    public static GitLabNamespaceCustomFieldsFilterBuilder builder() {
        return new GitLabNamespaceCustomFieldsFilterBuilder();
    }

    public static GitLabNamespaceCustomFieldsFilterBuilder builder(final GitLabNamespaceCustomFieldsFilter from) {
        return new GitLabNamespaceCustomFieldsFilterBuilder()
                .active(from.active())
                .fieldType(from.fieldType())
                .search(from.search())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabNamespaceCustomFieldsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabNamespaceCustomFieldsFilterBuilder fieldType(final GitLabCustomFieldType fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public GitLabNamespaceCustomFieldsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceCustomFieldsFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabNamespaceCustomFieldsFilter build() {
        return new GitLabNamespaceCustomFieldsFilter(active, fieldType, search, workItemTypeId);
    }
}
