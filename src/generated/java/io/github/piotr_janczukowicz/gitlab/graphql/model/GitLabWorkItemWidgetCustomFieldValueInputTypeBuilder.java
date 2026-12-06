package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder {

    private String customFieldId;
    private List<String> selectedOptionIds;
    private Double numberValue;
    private String textValue;
    private LocalDate dateValue;

    private GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder() {}

    public static GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder builder() {
        return new GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder();
    }

    public static GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder builder(final GitLabWorkItemWidgetCustomFieldValueInputType from) {
        return new GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder()
                .customFieldId(from.customFieldId())
                .selectedOptionIds(from.selectedOptionIds())
                .numberValue(from.numberValue())
                .textValue(from.textValue())
                .dateValue(from.dateValue());
    }

    public GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder customFieldId(final String customFieldId) {
        this.customFieldId = customFieldId;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder selectedOptionIds(final List<String> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder dateValue(final LocalDate dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitLabWorkItemWidgetCustomFieldValueInputType build() {
        return new GitLabWorkItemWidgetCustomFieldValueInputType(customFieldId, selectedOptionIds, numberValue, textValue, dateValue);
    }
}
