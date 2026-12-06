package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMlModelsOrderBy {
    NAME("NAME"),
    CREATED_AT("CREATED_AT"),
    UPDATED_AT("UPDATED_AT"),
    ID("ID");

    private static final EnumUtils.ValueIndex<GitLabMlModelsOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabMlModelsOrderBy.class, GitLabMlModelsOrderBy::value);

    private final String value;

    GitLabMlModelsOrderBy(final String value) {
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
    public static GitLabMlModelsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "ml models order by");
    }
}
