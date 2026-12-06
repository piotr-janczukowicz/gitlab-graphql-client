package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactRegistryRepositorySort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    LAST_UPDATED_AT_ASC("LAST_UPDATED_AT_ASC"),
    LAST_UPDATED_AT_DESC("LAST_UPDATED_AT_DESC"),
    DOWNLOADS_COUNT_ASC("DOWNLOADS_COUNT_ASC"),
    DOWNLOADS_COUNT_DESC("DOWNLOADS_COUNT_DESC"),
    SIZE_BYTES_ASC("SIZE_BYTES_ASC"),
    SIZE_BYTES_DESC("SIZE_BYTES_DESC");

    private static final EnumUtils.ValueIndex<GitLabArtifactRegistryRepositorySort> VALUE_INDEX =
            EnumUtils.index(GitLabArtifactRegistryRepositorySort.class, GitLabArtifactRegistryRepositorySort::value);

    private final String value;

    GitLabArtifactRegistryRepositorySort(final String value) {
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
    public static GitLabArtifactRegistryRepositorySort of(final String value) {
        return VALUE_INDEX.require(value, "artifact registry repository sort");
    }
}
