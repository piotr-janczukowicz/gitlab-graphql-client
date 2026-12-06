package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCodequalityReportsComparerReportGenerationStatus {
    PARSED("PARSED"),
    PARSING("PARSING"),
    ERROR("ERROR"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCodequalityReportsComparerReportGenerationStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCodequalityReportsComparerReportGenerationStatus.class,
                    GitLabCodequalityReportsComparerReportGenerationStatus::value);

    private final String value;

    GitLabCodequalityReportsComparerReportGenerationStatus(final String value) {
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
    public static GitLabCodequalityReportsComparerReportGenerationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
