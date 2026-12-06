package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder {

    private String customFieldId;
    private String customFieldName;
    private List<String> selectedOptionIds;
    private List<String> selectedOptionValues;

    private GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder() {}

    public static GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder builder() {
        return new GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder();
    }

    public static GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder builder(final GitLabWorkItemWidgetCustomFieldFilterInputType from) {
        return new GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder()
                .customFieldId(from.customFieldId())
                .customFieldName(from.customFieldName())
                .selectedOptionIds(from.selectedOptionIds())
                .selectedOptionValues(from.selectedOptionValues());
    }

    public GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder customFieldId(final String customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder customFieldName(final String customFieldName) {
        this.customFieldName = customFieldName;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder selectedOptionIds(final List<String> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder selectedOptionValues(final List<String> selectedOptionValues) {
        this.selectedOptionValues = selectedOptionValues;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldFilterInputType build() {
        return new GitLabWorkItemWidgetCustomFieldFilterInputType(customFieldId, customFieldName, selectedOptionIds, selectedOptionValues);
    }
}
