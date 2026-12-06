package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMeasurementIdentifier {
    PROJECTS("PROJECTS"),
    USERS("USERS"),
    ISSUES("ISSUES"),
    MERGE_REQUESTS("MERGE_REQUESTS"),
    GROUPS("GROUPS"),
    PIPELINES("PIPELINES"),
    PIPELINES_SUCCEEDED("PIPELINES_SUCCEEDED"),
    PIPELINES_FAILED("PIPELINES_FAILED"),
    PIPELINES_CANCELED("PIPELINES_CANCELED"),
    PIPELINES_SKIPPED("PIPELINES_SKIPPED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMeasurementIdentifier> VALUE_INDEX =
            EnumUtils.index(GitLabMeasurementIdentifier.class, constant -> constant.value);

    private final String value;

    GitLabMeasurementIdentifier(final String value) {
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
    public static GitLabMeasurementIdentifier of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
