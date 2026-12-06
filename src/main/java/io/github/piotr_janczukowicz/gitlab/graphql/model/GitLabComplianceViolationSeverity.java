package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabComplianceViolationSeverity {
    INFO("INFO"),
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH("HIGH"),
    CRITICAL("CRITICAL"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabComplianceViolationSeverity> VALUE_INDEX =
            EnumUtils.index(GitLabComplianceViolationSeverity.class, GitLabComplianceViolationSeverity::value);

    private final String value;

    GitLabComplianceViolationSeverity(final String value) {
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
    public static GitLabComplianceViolationSeverity of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
