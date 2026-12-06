package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSecretsManagementAction {
    READ("READ"),
    READ_VALUE("READ_VALUE"),
    CREATE("CREATE"),
    UPDATE("UPDATE"),
    @Deprecated(since = "19.6")
    WRITE("WRITE"),
    DELETE("DELETE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecretsManagementAction> VALUE_INDEX =
            EnumUtils.index(GitLabSecretsManagementAction.class, constant -> constant.value);

    private final String value;

    GitLabSecretsManagementAction(final String value) {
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
    public static GitLabSecretsManagementAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
