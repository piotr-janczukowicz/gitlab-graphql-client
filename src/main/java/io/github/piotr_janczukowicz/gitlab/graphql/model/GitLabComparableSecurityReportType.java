package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabComparableSecurityReportType {
    SAST("SAST"),
    SECRET_DETECTION("SECRET_DETECTION"),
    CONTAINER_SCANNING("CONTAINER_SCANNING"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    DAST("DAST"),
    COVERAGE_FUZZING("COVERAGE_FUZZING"),
    API_FUZZING("API_FUZZING"),
    SARIF("SARIF");

    private static final EnumUtils.ValueIndex<GitLabComparableSecurityReportType> VALUE_INDEX =
            EnumUtils.index(GitLabComparableSecurityReportType.class, GitLabComparableSecurityReportType::value);

    private final String value;

    GitLabComparableSecurityReportType(final String value) {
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
    public static GitLabComparableSecurityReportType of(final String value) {
        return VALUE_INDEX.require(value, "comparable security report type");
    }
}
