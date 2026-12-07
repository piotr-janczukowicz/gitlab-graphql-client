package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDuoWorkflowAgentSessionAction {
    STARTED("STARTED"),
    COMPLETED("COMPLETED"),
    FAILED("FAILED"),
    STOPPED("STOPPED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowAgentSessionAction> VALUE_INDEX =
            EnumUtils.index(GitLabDuoWorkflowAgentSessionAction.class, GitLabDuoWorkflowAgentSessionAction::value);

    private final String value;

    GitLabDuoWorkflowAgentSessionAction(final String value) {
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
    public static GitLabDuoWorkflowAgentSessionAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
