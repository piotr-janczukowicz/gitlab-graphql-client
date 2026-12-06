package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabValueStreamDashboardProjectLevelMetric {
    ISSUES("ISSUES"),
    MERGE_REQUESTS("MERGE_REQUESTS"),
    PIPELINES("PIPELINES"),
    CONTRIBUTORS("CONTRIBUTORS");

    private static final EnumUtils.ValueIndex<GitLabValueStreamDashboardProjectLevelMetric> VALUE_INDEX =
            EnumUtils.index(
                    GitLabValueStreamDashboardProjectLevelMetric.class,
                    GitLabValueStreamDashboardProjectLevelMetric::value);

    private final String value;

    GitLabValueStreamDashboardProjectLevelMetric(final String value) {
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
    public static GitLabValueStreamDashboardProjectLevelMetric of(final String value) {
        return VALUE_INDEX.require(value, "value stream dashboard project level metric");
    }
}
