package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPolicyViolationStatus {
    FAILED("FAILED"),
    RUNNING("RUNNING"),
    WARNING("WARNING"),
    SKIPPED("SKIPPED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPolicyViolationStatus> VALUE_INDEX =
            EnumUtils.index(GitLabPolicyViolationStatus.class, GitLabPolicyViolationStatus::value);

    private final String value;

    GitLabPolicyViolationStatus(final String value) {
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
    public static GitLabPolicyViolationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
