package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabRegistryState {
    PENDING("PENDING"),
    STARTED("STARTED"),
    SYNCED("SYNCED"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabRegistryState> VALUE_INDEX =
            EnumUtils.index(GitLabRegistryState.class, GitLabRegistryState::value);

    private final String value;

    GitLabRegistryState(final String value) {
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
    public static GitLabRegistryState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
