package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabComplianceViolationReason {
    APPROVED_BY_MERGE_REQUEST_AUTHOR("APPROVED_BY_MERGE_REQUEST_AUTHOR"),
    APPROVED_BY_COMMITTER("APPROVED_BY_COMMITTER"),
    APPROVED_BY_INSUFFICIENT_USERS("APPROVED_BY_INSUFFICIENT_USERS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabComplianceViolationReason> VALUE_INDEX =
            EnumUtils.index(GitLabComplianceViolationReason.class, GitLabComplianceViolationReason::value);

    private final String value;

    GitLabComplianceViolationReason(final String value) {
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
    public static GitLabComplianceViolationReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
