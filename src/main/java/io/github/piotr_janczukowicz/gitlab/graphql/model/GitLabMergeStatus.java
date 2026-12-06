package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMergeStatus {
    UNCHECKED("UNCHECKED"),
    CHECKING("CHECKING"),
    CAN_BE_MERGED("CAN_BE_MERGED"),
    CANNOT_BE_MERGED("CANNOT_BE_MERGED"),
    CANNOT_BE_MERGED_RECHECK("CANNOT_BE_MERGED_RECHECK"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeStatus> VALUE_INDEX =
            EnumUtils.index(GitLabMergeStatus.class, GitLabMergeStatus::value);

    private final String value;

    GitLabMergeStatus(final String value) {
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
    public static GitLabMergeStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
