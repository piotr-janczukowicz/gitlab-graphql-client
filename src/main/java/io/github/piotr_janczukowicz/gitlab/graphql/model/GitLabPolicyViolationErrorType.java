package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPolicyViolationErrorType {
    SCAN_REMOVED("SCAN_REMOVED"),
    ARTIFACTS_MISSING("ARTIFACTS_MISSING"),
    SCAN_NOT_SUCCEEDED("SCAN_NOT_SUCCEEDED"),
    SCAN_RESULTS_UNAVAILABLE("SCAN_RESULTS_UNAVAILABLE"),
    TARGET_SCAN_MISSING("TARGET_SCAN_MISSING"),
    TARGET_PIPELINE_MISSING("TARGET_PIPELINE_MISSING"),
    EVALUATION_SKIPPED("EVALUATION_SKIPPED"),
    PIPELINE_FAILED("PIPELINE_FAILED"),
    UNKNOWN("UNKNOWN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPolicyViolationErrorType> VALUE_INDEX =
            EnumUtils.index(GitLabPolicyViolationErrorType.class, GitLabPolicyViolationErrorType::value);

    private final String value;

    GitLabPolicyViolationErrorType(final String value) {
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
    public static GitLabPolicyViolationErrorType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
