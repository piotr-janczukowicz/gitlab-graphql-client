package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactRegistryVersionSort {
    CREATED_AT_ASC("CREATED_AT_ASC"),
    CREATED_AT_DESC("CREATED_AT_DESC"),
    VERSION_ASC("VERSION_ASC"),
    VERSION_DESC("VERSION_DESC");

    private static final EnumUtils.ValueIndex<GitLabArtifactRegistryVersionSort> VALUE_INDEX =
            EnumUtils.index(GitLabArtifactRegistryVersionSort.class, GitLabArtifactRegistryVersionSort::value);

    private final String value;

    GitLabArtifactRegistryVersionSort(final String value) {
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
    public static GitLabArtifactRegistryVersionSort of(final String value) {
        return VALUE_INDEX.require(value, "artifact registry version sort");
    }
}
