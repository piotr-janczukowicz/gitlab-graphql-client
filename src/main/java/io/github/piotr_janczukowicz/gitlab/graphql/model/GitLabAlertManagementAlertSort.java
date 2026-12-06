package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAlertManagementAlertSort {
    STARTED_AT_ASC("STARTED_AT_ASC"),
    STARTED_AT_DESC("STARTED_AT_DESC"),
    ENDED_AT_ASC("ENDED_AT_ASC"),
    ENDED_AT_DESC("ENDED_AT_DESC"),
    CREATED_TIME_ASC("CREATED_TIME_ASC"),
    CREATED_TIME_DESC("CREATED_TIME_DESC"),
    UPDATED_TIME_ASC("UPDATED_TIME_ASC"),
    UPDATED_TIME_DESC("UPDATED_TIME_DESC"),
    EVENT_COUNT_ASC("EVENT_COUNT_ASC"),
    EVENT_COUNT_DESC("EVENT_COUNT_DESC"),
    SEVERITY_ASC("SEVERITY_ASC"),
    SEVERITY_DESC("SEVERITY_DESC"),
    STATUS_ASC("STATUS_ASC"),
    STATUS_DESC("STATUS_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabAlertManagementAlertSort> VALUE_INDEX =
            EnumUtils.index(GitLabAlertManagementAlertSort.class, GitLabAlertManagementAlertSort::value);

    private final String value;

    GitLabAlertManagementAlertSort(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabAlertManagementAlertSort of(final String value) {
        return VALUE_INDEX.require(value, "alert management alert sort");
    }
}
