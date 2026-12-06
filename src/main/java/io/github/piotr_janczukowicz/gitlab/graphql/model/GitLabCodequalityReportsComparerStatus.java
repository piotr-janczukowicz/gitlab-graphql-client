package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCodequalityReportsComparerStatus {
    SUCCESS("SUCCESS"),
    FAILED("FAILED"),
    NOT_FOUND("NOT_FOUND"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCodequalityReportsComparerStatus> VALUE_INDEX = EnumUtils.index(
            GitLabCodequalityReportsComparerStatus.class, GitLabCodequalityReportsComparerStatus::value);

    private final String value;

    GitLabCodequalityReportsComparerStatus(final String value) {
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
    public static GitLabCodequalityReportsComparerStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
