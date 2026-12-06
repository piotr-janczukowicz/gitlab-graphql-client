package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOpenTelemetryMetricType {
    GAUGE_TYPE("GAUGE_TYPE"),
    SUM_TYPE("SUM_TYPE"),
    HISTOGRAM_TYPE("HISTOGRAM_TYPE"),
    EXPONENTIAL_HISTOGRAM_TYPE("EXPONENTIAL_HISTOGRAM_TYPE");

    private static final EnumUtils.ValueIndex<GitLabOpenTelemetryMetricType> VALUE_INDEX =
            EnumUtils.index(GitLabOpenTelemetryMetricType.class, GitLabOpenTelemetryMetricType::value);

    private final String value;

    GitLabOpenTelemetryMetricType(final String value) {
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
    public static GitLabOpenTelemetryMetricType of(final String value) {
        return VALUE_INDEX.require(value, "open telemetry metric type");
    }
}
