package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSubscriptionsUserSort {
    ID_ASC("ID_ASC"),
    ID_DESC("ID_DESC"),
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    LAST_ACTIVITY_ON_ASC("LAST_ACTIVITY_ON_ASC"),
    LAST_ACTIVITY_ON_DESC("LAST_ACTIVITY_ON_DESC");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionsUserSort> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionsUserSort.class, GitLabSubscriptionsUserSort::value);

    private final String value;

    GitLabSubscriptionsUserSort(final String value) {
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
    public static GitLabSubscriptionsUserSort of(final String value) {
        return VALUE_INDEX.require(value, "subscriptions user sort");
    }
}
