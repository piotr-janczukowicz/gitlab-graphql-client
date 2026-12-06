package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMergeRequestConflictStatus {
    HAS_CONFLICTS("HAS_CONFLICTS"),
    NO_CONFLICTS("NO_CONFLICTS"),
    UNCHECKED("UNCHECKED"),
    BRANCH_MISSING("BRANCH_MISSING"),
    NO_PUSH_ACCESS("NO_PUSH_ACCESS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeRequestConflictStatus> VALUE_INDEX =
            EnumUtils.index(GitLabMergeRequestConflictStatus.class, GitLabMergeRequestConflictStatus::value);

    private final String value;

    GitLabMergeRequestConflictStatus(final String value) {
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
    public static GitLabMergeRequestConflictStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
