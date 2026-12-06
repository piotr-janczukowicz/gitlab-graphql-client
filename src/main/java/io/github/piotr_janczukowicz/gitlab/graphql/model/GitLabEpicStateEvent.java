package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitLabEpicStateEvent {
    REOPEN("REOPEN"),
    CLOSE("CLOSE");

    private static final EnumUtils.ValueIndex<GitLabEpicStateEvent> VALUE_INDEX =
            EnumUtils.index(GitLabEpicStateEvent.class, GitLabEpicStateEvent::value);

    private final String value;

    GitLabEpicStateEvent(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabEpicStateEvent of(final String value) {
        return VALUE_INDEX.require(value, "epic state event");
    }
}
