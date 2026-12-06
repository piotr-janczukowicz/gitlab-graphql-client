package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMergeTrainEnforcement {
    ALLOW_BYPASS("ALLOW_BYPASS"),
    ENFORCE_FOR_ALL_USERS("ENFORCE_FOR_ALL_USERS"),
    ENFORCE_WITH_OWNER_OVERRIDE("ENFORCE_WITH_OWNER_OVERRIDE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeTrainEnforcement> VALUE_INDEX =
            EnumUtils.index(GitLabMergeTrainEnforcement.class, constant -> constant.value);

    private final String value;

    GitLabMergeTrainEnforcement(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabMergeTrainEnforcement of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
