package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTestCaseStatus {
    ERROR("error"),
    FAILED("failed"),
    SUCCESS("success"),
    SKIPPED("skipped"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabTestCaseStatus> VALUE_INDEX =
            EnumUtils.index(GitLabTestCaseStatus.class, GitLabTestCaseStatus::value);

    private final String value;

    GitLabTestCaseStatus(final String value) {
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
    public static GitLabTestCaseStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
