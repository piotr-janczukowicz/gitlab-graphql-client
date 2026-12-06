package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTrainingUrlRequestStatus {
    PENDING("PENDING"),
    COMPLETED("COMPLETED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabTrainingUrlRequestStatus> VALUE_INDEX =
            EnumUtils.index(GitLabTrainingUrlRequestStatus.class, GitLabTrainingUrlRequestStatus::value);

    private final String value;

    GitLabTrainingUrlRequestStatus(final String value) {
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
    public static GitLabTrainingUrlRequestStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
