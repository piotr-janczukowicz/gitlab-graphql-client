package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDuoWorkflowFailureCategory {
    USER_FIXABLE("USER_FIXABLE"),
    TRANSIENT("TRANSIENT"),
    STOPPED_PART_WAY("STOPPED_PART_WAY"),
    UNKNOWN("UNKNOWN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowFailureCategory> VALUE_INDEX =
            EnumUtils.index(GitLabDuoWorkflowFailureCategory.class, GitLabDuoWorkflowFailureCategory::value);

    private final String value;

    GitLabDuoWorkflowFailureCategory(final String value) {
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
    public static GitLabDuoWorkflowFailureCategory of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
