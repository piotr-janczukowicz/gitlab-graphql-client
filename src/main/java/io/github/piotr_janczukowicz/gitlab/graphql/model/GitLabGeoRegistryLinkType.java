package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGeoRegistryLinkType {
    VIEW_MODEL("VIEW_MODEL"),
    MODEL_DOCS("MODEL_DOCS"),
    TROUBLESHOOTING("TROUBLESHOOTING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabGeoRegistryLinkType> VALUE_INDEX =
            EnumUtils.index(GitLabGeoRegistryLinkType.class, GitLabGeoRegistryLinkType::value);

    private final String value;

    GitLabGeoRegistryLinkType(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabGeoRegistryLinkType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
