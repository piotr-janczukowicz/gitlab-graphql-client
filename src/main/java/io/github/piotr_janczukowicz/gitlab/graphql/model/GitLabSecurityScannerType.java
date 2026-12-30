package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSecurityScannerType {
    SAST("SAST"),
    SAST_ADVANCED("SAST_ADVANCED"),
    SAST_IAC("SAST_IAC"),
    DAST("DAST"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    CONTAINER_SCANNING("CONTAINER_SCANNING"),
    SECRET_DETECTION("SECRET_DETECTION"),
    COVERAGE_FUZZING("COVERAGE_FUZZING"),
    API_FUZZING("API_FUZZING"),
    CLUSTER_IMAGE_SCANNING("CLUSTER_IMAGE_SCANNING"),
    BUSINESS_LOGIC("BUSINESS_LOGIC"),
    SKILL_ANALYZER("SKILL_ANALYZER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecurityScannerType> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityScannerType.class, GitLabSecurityScannerType::value);

    private final String value;

    GitLabSecurityScannerType(final String value) {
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
    public static GitLabSecurityScannerType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
