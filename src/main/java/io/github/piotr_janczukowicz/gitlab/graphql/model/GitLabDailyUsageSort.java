package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDailyUsageSort {
    DATE_ASC("DATE_ASC"),
    DATE_DESC("DATE_DESC"),
    CREDITS_USED_ASC("CREDITS_USED_ASC"),
    CREDITS_USED_DESC("CREDITS_USED_DESC");

    private static final EnumUtils.ValueIndex<GitLabDailyUsageSort> VALUE_INDEX =
            EnumUtils.index(GitLabDailyUsageSort.class, GitLabDailyUsageSort::value);

    private final String value;

    GitLabDailyUsageSort(final String value) {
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
    public static GitLabDailyUsageSort of(final String value) {
        return VALUE_INDEX.require(value, "daily usage sort");
    }
}
