package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContactSort {
    FIRST_NAME_ASC("FIRST_NAME_ASC"),
    FIRST_NAME_DESC("FIRST_NAME_DESC"),
    LAST_NAME_ASC("LAST_NAME_ASC"),
    LAST_NAME_DESC("LAST_NAME_DESC"),
    EMAIL_ASC("EMAIL_ASC"),
    EMAIL_DESC("EMAIL_DESC"),
    PHONE_ASC("PHONE_ASC"),
    PHONE_DESC("PHONE_DESC"),
    DESCRIPTION_ASC("DESCRIPTION_ASC"),
    DESCRIPTION_DESC("DESCRIPTION_DESC"),
    ORGANIZATION_ASC("ORGANIZATION_ASC"),
    ORGANIZATION_DESC("ORGANIZATION_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC");

    private static final EnumUtils.ValueIndex<GitLabContactSort> VALUE_INDEX =
            EnumUtils.index(GitLabContactSort.class, GitLabContactSort::value);

    private final String value;

    GitLabContactSort(final String value) {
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
    public static GitLabContactSort of(final String value) {
        return VALUE_INDEX.require(value, "contact sort");
    }
}
