package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSubscriptionUsageUserSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    TOTAL_CREDITS_USED_ASC("TOTAL_CREDITS_USED_ASC"),
    TOTAL_CREDITS_USED_DESC("TOTAL_CREDITS_USED_DESC");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionUsageUserSort> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionUsageUserSort.class, GitLabSubscriptionUsageUserSort::value);

    private final String value;

    GitLabSubscriptionUsageUserSort(final String value) {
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
    public static GitLabSubscriptionUsageUserSort of(final String value) {
        return VALUE_INDEX.require(value, "subscription usage user sort");
    }
}
