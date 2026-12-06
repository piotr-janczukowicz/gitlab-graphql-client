package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAnalyticsAggregationPeriod {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH");

    private static final EnumUtils.ValueIndex<GitLabAnalyticsAggregationPeriod> VALUE_INDEX =
            EnumUtils.index(GitLabAnalyticsAggregationPeriod.class, GitLabAnalyticsAggregationPeriod::value);

    private final String value;

    GitLabAnalyticsAggregationPeriod(final String value) {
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
    public static GitLabAnalyticsAggregationPeriod of(final String value) {
        return VALUE_INDEX.require(value, "analytics aggregation period");
    }
}
