package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectTrackedContext {
    BRANCH("BRANCH"),
    TAG("TAG");

    private static final EnumUtils.ValueIndex<GitLabProjectTrackedContext> VALUE_INDEX =
            EnumUtils.index(GitLabProjectTrackedContext.class, GitLabProjectTrackedContext::value);

    private final String value;

    GitLabProjectTrackedContext(final String value) {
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
    public static GitLabProjectTrackedContext of(final String value) {
        return VALUE_INDEX.require(value, "project tracked context");
    }
}
