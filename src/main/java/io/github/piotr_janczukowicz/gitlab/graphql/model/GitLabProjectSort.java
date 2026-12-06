package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectSort {
    ID_ASC("ID_ASC"),
    ID_DESC("ID_DESC"),
    LATEST_ACTIVITY_ASC("LATEST_ACTIVITY_ASC"),
    LATEST_ACTIVITY_DESC("LATEST_ACTIVITY_DESC"),
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    PATH_ASC("PATH_ASC"),
    PATH_DESC("PATH_DESC"),
    STARS_ASC("STARS_ASC"),
    STARS_DESC("STARS_DESC"),
    STORAGE_SIZE_ASC("STORAGE_SIZE_ASC"),
    STORAGE_SIZE_DESC("STORAGE_SIZE_DESC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabProjectSort> VALUE_INDEX =
            EnumUtils.index(GitLabProjectSort.class, constant -> constant.value);

    private final String value;

    GitLabProjectSort(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabProjectSort of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
