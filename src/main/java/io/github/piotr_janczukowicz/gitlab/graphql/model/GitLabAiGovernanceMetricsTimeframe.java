package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiGovernanceMetricsTimeframe {
    LAST_24_HOURS("LAST_24_HOURS"),
    LAST_7_DAYS("LAST_7_DAYS"),
    LAST_30_DAYS("LAST_30_DAYS");

    private static final EnumUtils.ValueIndex<GitLabAiGovernanceMetricsTimeframe> VALUE_INDEX =
            EnumUtils.index(GitLabAiGovernanceMetricsTimeframe.class, GitLabAiGovernanceMetricsTimeframe::value);

    private final String value;

    GitLabAiGovernanceMetricsTimeframe(final String value) {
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
    public static GitLabAiGovernanceMetricsTimeframe of(final String value) {
        return VALUE_INDEX.require(value, "ai governance metrics timeframe");
    }
}
