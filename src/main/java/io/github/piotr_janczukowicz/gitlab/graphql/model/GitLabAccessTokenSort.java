package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAccessTokenSort {
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    EXPIRES_DESC("EXPIRES_DESC"),
    EXPIRES_ASC("EXPIRES_ASC"),
    LAST_USED_DESC("LAST_USED_DESC"),
    LAST_USED_ASC("LAST_USED_ASC"),
    ID_DESC("ID_DESC"),
    ID_ASC("ID_ASC"),
    NAME_DESC("NAME_DESC"),
    NAME_ASC("NAME_ASC");

    private static final EnumUtils.ValueIndex<GitLabAccessTokenSort> VALUE_INDEX =
            EnumUtils.index(GitLabAccessTokenSort.class, GitLabAccessTokenSort::value);

    private final String value;

    GitLabAccessTokenSort(final String value) {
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
    public static GitLabAccessTokenSort of(final String value) {
        return VALUE_INDEX.require(value, "access token sort");
    }
}
