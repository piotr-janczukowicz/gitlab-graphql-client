package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabImportSourceUserStatus {
    PENDING_REASSIGNMENT("PENDING_REASSIGNMENT"),
    AWAITING_APPROVAL("AWAITING_APPROVAL"),
    REASSIGNMENT_IN_PROGRESS("REASSIGNMENT_IN_PROGRESS"),
    REJECTED("REJECTED"),
    FAILED("FAILED"),
    COMPLETED("COMPLETED"),
    KEEP_AS_PLACEHOLDER("KEEP_AS_PLACEHOLDER"),
    REVOKED("REVOKED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabImportSourceUserStatus> VALUE_INDEX =
            EnumUtils.index(GitLabImportSourceUserStatus.class, constant -> constant.value);

    private final String value;

    GitLabImportSourceUserStatus(final String value) {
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
    public static GitLabImportSourceUserStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
