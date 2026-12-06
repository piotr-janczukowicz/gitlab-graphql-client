package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAvailableExportFields {
    ASSIGNEE("ASSIGNEE"),
    ASSIGNEE_USERNAME("ASSIGNEE_USERNAME"),
    AUTHOR("AUTHOR"),
    AUTHOR_USERNAME("AUTHOR_USERNAME"),
    CONFIDENTIAL("CONFIDENTIAL"),
    DESCRIPTION("DESCRIPTION"),
    ID("ID"),
    IID("IID"),
    LOCKED("LOCKED"),
    START_DATE("START_DATE"),
    DUE_DATE("DUE_DATE"),
    CLOSED_AT("CLOSED_AT"),
    CREATED_AT("CREATED_AT"),
    UPDATED_AT("UPDATED_AT"),
    MILESTONE("MILESTONE"),
    PARENT_ID("PARENT_ID"),
    PARENT_IID("PARENT_IID"),
    PARENT_TITLE("PARENT_TITLE"),
    STATE("STATE"),
    TITLE("TITLE"),
    TIME_ESTIMATE("TIME_ESTIMATE"),
    TIME_SPENT("TIME_SPENT"),
    TYPE("TYPE"),
    URL("URL"),
    WEIGHT("WEIGHT");

    private static final EnumUtils.ValueIndex<GitLabAvailableExportFields> VALUE_INDEX =
            EnumUtils.index(GitLabAvailableExportFields.class, GitLabAvailableExportFields::value);

    private final String value;

    GitLabAvailableExportFields(final String value) {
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
    public static GitLabAvailableExportFields of(final String value) {
        return VALUE_INDEX.require(value, "available export fields");
    }
}
