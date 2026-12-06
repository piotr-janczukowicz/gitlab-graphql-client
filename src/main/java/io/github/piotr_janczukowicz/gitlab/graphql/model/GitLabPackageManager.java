package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackageManager {
    BUNDLER("BUNDLER"),
    YARN("YARN"),
    NPM("NPM"),
    PNPM("PNPM"),
    BUN("BUN"),
    MAVEN("MAVEN"),
    COMPOSER("COMPOSER"),
    PIP("PIP"),
    CONAN("CONAN"),
    GO("GO"),
    NUGET("NUGET"),
    SBT("SBT"),
    GRADLE("GRADLE"),
    PIPENV("PIPENV"),
    POETRY("POETRY"),
    SETUPTOOLS("SETUPTOOLS"),
    APK("APK"),
    CONDA("CONDA"),
    PUB("PUB"),
    CARGO("CARGO"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPackageManager> VALUE_INDEX =
            EnumUtils.index(GitLabPackageManager.class, constant -> constant.value);

    private final String value;

    GitLabPackageManager(final String value) {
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
    public static GitLabPackageManager of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
