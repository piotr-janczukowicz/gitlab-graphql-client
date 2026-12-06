package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAiAdditionalContextCategory {
    FILE("FILE"),
    SNIPPET("SNIPPET"),
    MERGE_REQUEST("MERGE_REQUEST"),
    ISSUE("ISSUE"),
    DEPENDENCY("DEPENDENCY"),
    LOCAL_GIT("LOCAL_GIT"),
    TERMINAL("TERMINAL"),
    USER_RULE("USER_RULE"),
    REPOSITORY("REPOSITORY"),
    DIRECTORY("DIRECTORY"),
    AGENT_USER_ENVIRONMENT("AGENT_USER_ENVIRONMENT"),
    ATTACHMENTS("ATTACHMENTS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiAdditionalContextCategory> VALUE_INDEX =
            EnumUtils.index(GitLabAiAdditionalContextCategory.class, constant -> constant.value);

    private final String value;

    GitLabAiAdditionalContextCategory(final String value) {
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
    public static GitLabAiAdditionalContextCategory of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
