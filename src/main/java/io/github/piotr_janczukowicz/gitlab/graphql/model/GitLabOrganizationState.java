package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrganizationState {
    @Experimental
    UNCONFIRMED("UNCONFIRMED"),
    @Experimental
    SOFT_DELETED("SOFT_DELETED"),
    @Experimental
    DELETION_IN_PROGRESS("DELETION_IN_PROGRESS"),
    @Experimental
    CONFIRMED("CONFIRMED"),
    @Experimental
    ACTIVE("ACTIVE"),
    @Experimental
    MAINTENANCE_INITIALIZATION("MAINTENANCE_INITIALIZATION"),
    @Experimental
    MAINTENANCE("MAINTENANCE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrganizationState> VALUE_INDEX =
            EnumUtils.index(GitLabOrganizationState.class, constant -> constant.value);

    private final String value;

    GitLabOrganizationState(final String value) {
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
    public static GitLabOrganizationState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
