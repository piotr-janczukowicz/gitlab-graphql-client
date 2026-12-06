package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrganizationGroupProjectSort {
    @Experimental
    NAME_DESC("NAME_DESC"),
    @Experimental
    NAME_ASC("NAME_ASC"),
    UPDATED_DESC("UPDATED_DESC"),
    UPDATED_ASC("UPDATED_ASC"),
    CREATED_DESC("CREATED_DESC"),
    CREATED_ASC("CREATED_ASC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrganizationGroupProjectSort> VALUE_INDEX =
            EnumUtils.index(GitLabOrganizationGroupProjectSort.class, constant -> constant.value);

    private final String value;

    GitLabOrganizationGroupProjectSort(final String value) {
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
    public static GitLabOrganizationGroupProjectSort of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
