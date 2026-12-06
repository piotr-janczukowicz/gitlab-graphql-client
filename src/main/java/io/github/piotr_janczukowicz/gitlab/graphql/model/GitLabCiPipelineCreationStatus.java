package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiPipelineCreationStatus {
    FAILED("FAILED"),
    IN_PROGRESS("IN_PROGRESS"),
    SUCCEEDED("SUCCEEDED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiPipelineCreationStatus> VALUE_INDEX =
            EnumUtils.index(GitLabCiPipelineCreationStatus.class, GitLabCiPipelineCreationStatus::value);

    private final String value;

    GitLabCiPipelineCreationStatus(final String value) {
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
    public static GitLabCiPipelineCreationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
