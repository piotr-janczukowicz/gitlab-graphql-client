package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder {

    private List<String> customFieldIds;

    private GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder() {}

    public static GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder builder() {
        return new GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder();
    }

    public static GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder builder(final GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter from) {
        return new GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder()
                .customFieldIds(from.customFieldIds());
    }

    public GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder customFieldIds(final List<String> customFieldIds) {
        this.customFieldIds = customFieldIds;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter build() {
        return new GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter(customFieldIds);
    }
}
