package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDismissalType {
    POLICY_FALSE_POSITIVE("POLICY_FALSE_POSITIVE"),
    SCANNER_FALSE_POSITIVE("SCANNER_FALSE_POSITIVE"),
    EMERGENCY_HOT_FIX("EMERGENCY_HOT_FIX"),
    OTHER("OTHER");

    private static final EnumUtils.ValueIndex<GitLabDismissalType> VALUE_INDEX =
            EnumUtils.index(GitLabDismissalType.class, GitLabDismissalType::value);

    private final String value;

    GitLabDismissalType(final String value) {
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
    public static GitLabDismissalType of(final String value) {
        return VALUE_INDEX.require(value, "dismissal type");
    }
}
