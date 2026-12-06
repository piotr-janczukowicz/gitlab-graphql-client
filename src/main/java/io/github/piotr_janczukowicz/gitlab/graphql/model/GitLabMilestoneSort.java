package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMilestoneSort {
    DUE_DATE_ASC("DUE_DATE_ASC"),
    DUE_DATE_DESC("DUE_DATE_DESC"),
    EXPIRED_LAST_DUE_DATE_ASC("EXPIRED_LAST_DUE_DATE_ASC"),
    EXPIRED_LAST_DUE_DATE_DESC("EXPIRED_LAST_DUE_DATE_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabMilestoneSort> VALUE_INDEX =
            EnumUtils.index(GitLabMilestoneSort.class, GitLabMilestoneSort::value);

    private final String value;

    GitLabMilestoneSort(final String value) {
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
    public static GitLabMilestoneSort of(final String value) {
        return VALUE_INDEX.require(value, "milestone sort");
    }
}
