package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabNamespaceProjectSort {
    SIMILARITY("SIMILARITY"),
    ACTIVITY_DESC("ACTIVITY_DESC"),
    STORAGE_SIZE_ASC("STORAGE_SIZE_ASC"),
    STORAGE_SIZE_DESC("STORAGE_SIZE_DESC"),
    PATH_ASC("PATH_ASC"),
    PATH_DESC("PATH_DESC"),
    FULL_PATH_ASC("FULL_PATH_ASC"),
    FULL_PATH_DESC("FULL_PATH_DESC"),
    REPOSITORY_SIZE_ASC("REPOSITORY_SIZE_ASC"),
    REPOSITORY_SIZE_DESC("REPOSITORY_SIZE_DESC"),
    SNIPPETS_SIZE_ASC("SNIPPETS_SIZE_ASC"),
    SNIPPETS_SIZE_DESC("SNIPPETS_SIZE_DESC"),
    BUILD_ARTIFACTS_SIZE_ASC("BUILD_ARTIFACTS_SIZE_ASC"),
    BUILD_ARTIFACTS_SIZE_DESC("BUILD_ARTIFACTS_SIZE_DESC"),
    LFS_OBJECTS_SIZE_ASC("LFS_OBJECTS_SIZE_ASC"),
    LFS_OBJECTS_SIZE_DESC("LFS_OBJECTS_SIZE_DESC"),
    PACKAGES_SIZE_ASC("PACKAGES_SIZE_ASC"),
    PACKAGES_SIZE_DESC("PACKAGES_SIZE_DESC"),
    WIKI_SIZE_ASC("WIKI_SIZE_ASC"),
    WIKI_SIZE_DESC("WIKI_SIZE_DESC"),
    CONTAINER_REGISTRY_SIZE_ASC("CONTAINER_REGISTRY_SIZE_ASC"),
    CONTAINER_REGISTRY_SIZE_DESC("CONTAINER_REGISTRY_SIZE_DESC"),
    EXCESS_REPO_STORAGE_SIZE_DESC("EXCESS_REPO_STORAGE_SIZE_DESC");

    private static final EnumUtils.ValueIndex<GitLabNamespaceProjectSort> VALUE_INDEX =
            EnumUtils.index(GitLabNamespaceProjectSort.class, GitLabNamespaceProjectSort::value);

    private final String value;

    GitLabNamespaceProjectSort(final String value) {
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
    public static GitLabNamespaceProjectSort of(final String value) {
        return VALUE_INDEX.require(value, "namespace project sort");
    }
}
