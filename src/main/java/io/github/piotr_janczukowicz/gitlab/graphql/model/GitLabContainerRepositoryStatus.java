package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerRepositoryStatus {
    DELETE_SCHEDULED("DELETE_SCHEDULED"),
    DELETE_FAILED("DELETE_FAILED"),
    DELETE_ONGOING("DELETE_ONGOING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabContainerRepositoryStatus> VALUE_INDEX =
            EnumUtils.index(GitLabContainerRepositoryStatus.class, GitLabContainerRepositoryStatus::value);

    private final String value;

    GitLabContainerRepositoryStatus(final String value) {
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
    public static GitLabContainerRepositoryStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
