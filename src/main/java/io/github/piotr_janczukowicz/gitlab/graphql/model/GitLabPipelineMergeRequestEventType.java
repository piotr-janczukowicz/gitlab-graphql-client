package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPipelineMergeRequestEventType {
    MERGED_RESULT("MERGED_RESULT"),
    DETACHED("DETACHED"),
    MERGE_TRAIN("MERGE_TRAIN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPipelineMergeRequestEventType> VALUE_INDEX =
            EnumUtils.index(GitLabPipelineMergeRequestEventType.class, GitLabPipelineMergeRequestEventType::value);

    private final String value;

    GitLabPipelineMergeRequestEventType(final String value) {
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
    public static GitLabPipelineMergeRequestEventType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
