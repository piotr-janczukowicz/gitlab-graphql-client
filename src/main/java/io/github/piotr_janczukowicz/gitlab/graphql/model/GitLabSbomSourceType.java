package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSbomSourceType {
    CONTAINER_SCANNING_FOR_REGISTRY("CONTAINER_SCANNING_FOR_REGISTRY"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    CONTAINER_SCANNING("CONTAINER_SCANNING"),
    NIL_SOURCE("NIL_SOURCE");

    private static final EnumUtils.ValueIndex<GitLabSbomSourceType> VALUE_INDEX =
            EnumUtils.index(GitLabSbomSourceType.class, GitLabSbomSourceType::value);

    private final String value;

    GitLabSbomSourceType(final String value) {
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
    public static GitLabSbomSourceType of(final String value) {
        return VALUE_INDEX.require(value, "sbom source type");
    }
}
