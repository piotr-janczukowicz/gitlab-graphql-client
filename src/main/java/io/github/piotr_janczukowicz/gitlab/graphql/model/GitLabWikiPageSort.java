package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabWikiPageSort {
    PATH_ASC("PATH_ASC"),
    PATH_DESC("PATH_DESC");

    private static final EnumUtils.ValueIndex<GitLabWikiPageSort> VALUE_INDEX =
            EnumUtils.index(GitLabWikiPageSort.class, GitLabWikiPageSort::value);

    private final String value;

    GitLabWikiPageSort(final String value) {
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
    public static GitLabWikiPageSort of(final String value) {
        return VALUE_INDEX.require(value, "wiki page sort");
    }
}
