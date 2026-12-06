package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSentryErrorStatus {
    RESOLVED("RESOLVED"),
    RESOLVED_IN_NEXT_RELEASE("RESOLVED_IN_NEXT_RELEASE"),
    UNRESOLVED("UNRESOLVED"),
    IGNORED("IGNORED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSentryErrorStatus> VALUE_INDEX =
            EnumUtils.index(GitLabSentryErrorStatus.class, GitLabSentryErrorStatus::value);

    private final String value;

    GitLabSentryErrorStatus(final String value) {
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
    public static GitLabSentryErrorStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
