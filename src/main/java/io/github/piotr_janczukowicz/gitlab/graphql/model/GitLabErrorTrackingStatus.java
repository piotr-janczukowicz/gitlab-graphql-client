package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabErrorTrackingStatus {
    SUCCESS("SUCCESS"),
    ERROR("ERROR"),
    NOT_FOUND("NOT_FOUND"),
    RETRY("RETRY"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabErrorTrackingStatus> VALUE_INDEX =
            EnumUtils.index(GitLabErrorTrackingStatus.class, GitLabErrorTrackingStatus::value);

    private final String value;

    GitLabErrorTrackingStatus(final String value) {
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
    public static GitLabErrorTrackingStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
