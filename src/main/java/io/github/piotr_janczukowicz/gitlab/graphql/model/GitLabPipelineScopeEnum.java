package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPipelineScopeEnum {
    RUNNING("RUNNING"),
    PENDING("PENDING"),
    FINISHED("FINISHED"),
    BRANCHES("BRANCHES"),
    TAGS("TAGS");

    private static final EnumUtils.ValueIndex<GitLabPipelineScopeEnum> VALUE_INDEX =
            EnumUtils.index(GitLabPipelineScopeEnum.class, GitLabPipelineScopeEnum::value);

    private final String value;

    GitLabPipelineScopeEnum(final String value) {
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
    public static GitLabPipelineScopeEnum of(final String value) {
        return VALUE_INDEX.require(value, "pipeline scope enum");
    }
}
