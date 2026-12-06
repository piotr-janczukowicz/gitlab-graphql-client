package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiFreezePeriodStatus {
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiFreezePeriodStatus> VALUE_INDEX =
            EnumUtils.index(GitLabCiFreezePeriodStatus.class, GitLabCiFreezePeriodStatus::value);

    private final String value;

    GitLabCiFreezePeriodStatus(final String value) {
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
    public static GitLabCiFreezePeriodStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
