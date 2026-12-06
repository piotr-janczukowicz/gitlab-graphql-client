package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTimeboxReportErrorReason {
    UNSUPPORTED("UNSUPPORTED"),
    MISSING_DATES("MISSING_DATES"),
    TOO_MANY_EVENTS("TOO_MANY_EVENTS"),
    TOO_MANY_DATA_POINTS("TOO_MANY_DATA_POINTS"),
    PRIORITY_ASC("PRIORITY_ASC"),
    PRIORITY_DESC("PRIORITY_DESC"),
    LABEL_PRIORITY_ASC("LABEL_PRIORITY_ASC"),
    LABEL_PRIORITY_DESC("LABEL_PRIORITY_DESC"),
    MILESTONE_DUE_ASC("MILESTONE_DUE_ASC"),
    MILESTONE_DUE_DESC("MILESTONE_DUE_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabTimeboxReportErrorReason> VALUE_INDEX =
            EnumUtils.index(GitLabTimeboxReportErrorReason.class, GitLabTimeboxReportErrorReason::value);

    private final String value;

    GitLabTimeboxReportErrorReason(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabTimeboxReportErrorReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
