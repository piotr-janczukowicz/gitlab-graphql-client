package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCustomFieldsFilterBuilder {

    private Boolean active;
    private GitLabCustomFieldType fieldType;
    private String search;
    private String workItemTypeId;

    private GitLabGroupCustomFieldsFilterBuilder() {}

    public static GitLabGroupCustomFieldsFilterBuilder builder() {
        return new GitLabGroupCustomFieldsFilterBuilder();
    }

    public static GitLabGroupCustomFieldsFilterBuilder builder(final GitLabGroupCustomFieldsFilter from) {
        return new GitLabGroupCustomFieldsFilterBuilder()
                .active(from.active())
                .fieldType(from.fieldType())
                .search(from.search())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabGroupCustomFieldsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupCustomFieldsFilterBuilder fieldType(final GitLabCustomFieldType fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public GitLabGroupCustomFieldsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupCustomFieldsFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabGroupCustomFieldsFilter build() {
        return new GitLabGroupCustomFieldsFilter(active, fieldType, search, workItemTypeId);
    }
}
