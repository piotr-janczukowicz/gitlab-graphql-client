package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMergeRequestSort {
    MERGED_AT_ASC("MERGED_AT_ASC"),
    MERGED_AT_DESC("MERGED_AT_DESC"),
    CLOSED_AT_ASC("CLOSED_AT_ASC"),
    CLOSED_AT_DESC("CLOSED_AT_DESC"),
    TITLE_ASC("TITLE_ASC"),
    TITLE_DESC("TITLE_DESC"),
    POPULARITY_ASC("POPULARITY_ASC"),
    POPULARITY_DESC("POPULARITY_DESC"),
    PRIORITY_ASC("PRIORITY_ASC"),
    PRIORITY_DESC("PRIORITY_DESC"),
    LABEL_PRIORITY_ASC("LABEL_PRIORITY_ASC"),
    LABEL_PRIORITY_DESC("LABEL_PRIORITY_DESC"),
    MILESTONE_DUE_ASC("MILESTONE_DUE_ASC"),
    MILESTONE_DUE_DESC("MILESTONE_DUE_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabMergeRequestSort> VALUE_INDEX =
            EnumUtils.index(GitLabMergeRequestSort.class, GitLabMergeRequestSort::value);

    private final String value;

    GitLabMergeRequestSort(final String value) {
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
    public static GitLabMergeRequestSort of(final String value) {
        return VALUE_INDEX.require(value, "merge request sort");
    }
}
