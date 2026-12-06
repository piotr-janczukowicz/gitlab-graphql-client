package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabTagSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    UPDATED_DESC("UPDATED_DESC"),
    VERSION_ASC("VERSION_ASC"),
    VERSION_DESC("VERSION_DESC");

    private static final EnumUtils.ValueIndex<GitLabTagSort> VALUE_INDEX =
            EnumUtils.index(GitLabTagSort.class, GitLabTagSort::value);

    private final String value;

    GitLabTagSort(final String value) {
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
    public static GitLabTagSort of(final String value) {
        return VALUE_INDEX.require(value, "tag sort");
    }
}
