package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackageDependencyType {
    DEPENDENCIES("DEPENDENCIES"),
    DEV_DEPENDENCIES("DEV_DEPENDENCIES"),
    BUNDLE_DEPENDENCIES("BUNDLE_DEPENDENCIES"),
    PEER_DEPENDENCIES("PEER_DEPENDENCIES"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPackageDependencyType> VALUE_INDEX =
            EnumUtils.index(GitLabPackageDependencyType.class, GitLabPackageDependencyType::value);

    private final String value;

    GitLabPackageDependencyType(final String value) {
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
    public static GitLabPackageDependencyType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
