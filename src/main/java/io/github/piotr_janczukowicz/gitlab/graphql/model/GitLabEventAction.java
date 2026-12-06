package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabEventAction {
    CREATED("CREATED"),
    UPDATED("UPDATED"),
    CLOSED("CLOSED"),
    REOPENED("REOPENED"),
    PUSHED("PUSHED"),
    COMMENTED("COMMENTED"),
    MERGED("MERGED"),
    JOINED("JOINED"),
    LEFT("LEFT"),
    DESTROYED("DESTROYED"),
    EXPIRED("EXPIRED"),
    APPROVED("APPROVED"),
    TRANSFERRED("TRANSFERRED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabEventAction> VALUE_INDEX =
            EnumUtils.index(GitLabEventAction.class, GitLabEventAction::value);

    private final String value;

    GitLabEventAction(final String value) {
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
    public static GitLabEventAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
