package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTodoTargetEnum {
    COMMIT("COMMIT"),
    ISSUE("ISSUE"),
    WORKITEM("WORKITEM"),
    MERGEREQUEST("MERGEREQUEST"),
    DESIGN("DESIGN"),
    ALERT("ALERT"),
    PROJECT("PROJECT"),
    NAMESPACE("NAMESPACE"),
    KEY("KEY"),
    WIKIPAGEMETA("WIKIPAGEMETA"),
    EPIC("EPIC"),
    USER("USER"),
    VULNERABILITY("VULNERABILITY"),
    COMPLIANCE_VIOLATION("COMPLIANCE_VIOLATION"),
    DUO_WORKFLOW("DUO_WORKFLOW"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabTodoTargetEnum> VALUE_INDEX =
            EnumUtils.index(GitLabTodoTargetEnum.class, constant -> constant.value);

    private final String value;

    GitLabTodoTargetEnum(final String value) {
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
    public static GitLabTodoTargetEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
