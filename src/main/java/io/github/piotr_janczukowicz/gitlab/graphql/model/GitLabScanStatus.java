package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabScanStatus {
    CREATED("CREATED"),
    SUCCEEDED("SUCCEEDED"),
    JOB_FAILED("JOB_FAILED"),
    REPORT_ERROR("REPORT_ERROR"),
    PREPARING("PREPARING"),
    PREPARATION_FAILED("PREPARATION_FAILED"),
    PURGED("PURGED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabScanStatus> VALUE_INDEX =
            EnumUtils.index(GitLabScanStatus.class, GitLabScanStatus::value);

    private final String value;

    GitLabScanStatus(final String value) {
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
    public static GitLabScanStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
