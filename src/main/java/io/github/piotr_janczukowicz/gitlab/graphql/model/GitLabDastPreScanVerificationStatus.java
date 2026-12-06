package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDastPreScanVerificationStatus {
    RUNNING("RUNNING"),
    COMPLETE("COMPLETE"),
    COMPLETE_WITH_ERRORS("COMPLETE_WITH_ERRORS"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDastPreScanVerificationStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDastPreScanVerificationStatus.class, GitLabDastPreScanVerificationStatus::value);

    private final String value;

    GitLabDastPreScanVerificationStatus(final String value) {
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
    public static GitLabDastPreScanVerificationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
