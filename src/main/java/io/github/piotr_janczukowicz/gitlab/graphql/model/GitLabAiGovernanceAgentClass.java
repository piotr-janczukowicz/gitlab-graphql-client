package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiGovernanceAgentClass {
    ALL("ALL"),
    INTERNAL_DAP("INTERNAL_DAP"),
    EXTERNAL("EXTERNAL");

    private static final EnumUtils.ValueIndex<GitLabAiGovernanceAgentClass> VALUE_INDEX =
            EnumUtils.index(GitLabAiGovernanceAgentClass.class, GitLabAiGovernanceAgentClass::value);

    private final String value;

    GitLabAiGovernanceAgentClass(final String value) {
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
    public static GitLabAiGovernanceAgentClass of(final String value) {
        return VALUE_INDEX.require(value, "ai governance agent class");
    }
}
