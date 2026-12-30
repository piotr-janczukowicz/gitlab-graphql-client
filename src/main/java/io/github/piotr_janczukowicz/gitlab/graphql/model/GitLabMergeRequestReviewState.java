package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMergeRequestReviewState {
    UNREVIEWED("UNREVIEWED"),
    REVIEWED("REVIEWED"),
    REQUESTED_CHANGES("REQUESTED_CHANGES"),
    APPROVED("APPROVED"),
    UNAPPROVED("UNAPPROVED"),
    REVIEW_STARTED("REVIEW_STARTED"),
    REVIEW_FAILED("REVIEW_FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeRequestReviewState> VALUE_INDEX =
            EnumUtils.index(GitLabMergeRequestReviewState.class, constant -> constant.value);

    private final String value;

    GitLabMergeRequestReviewState(final String value) {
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
    public static GitLabMergeRequestReviewState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
