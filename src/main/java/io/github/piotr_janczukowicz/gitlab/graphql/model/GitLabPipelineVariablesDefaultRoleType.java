package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabPipelineVariablesDefaultRoleType {
    NO_ONE_ALLOWED("NO_ONE_ALLOWED"),
    DEVELOPER("DEVELOPER"),
    MAINTAINER("MAINTAINER"),
    OWNER("OWNER");

    private static final EnumUtils.ValueIndex<GitLabPipelineVariablesDefaultRoleType> VALUE_INDEX = EnumUtils.index(
            GitLabPipelineVariablesDefaultRoleType.class, GitLabPipelineVariablesDefaultRoleType::value);

    private final String value;

    GitLabPipelineVariablesDefaultRoleType(final String value) {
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
    public static GitLabPipelineVariablesDefaultRoleType of(final String value) {
        return VALUE_INDEX.require(value, "pipeline variables default role type");
    }
}
