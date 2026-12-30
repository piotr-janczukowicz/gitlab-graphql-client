package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAnalyzerTypeForStatus {
    DEPENDENCY_SCANNING_POST_PROCESSING("DEPENDENCY_SCANNING_POST_PROCESSING"),
    SAST("SAST"),
    SAST_ADVANCED("SAST_ADVANCED"),
    SAST_IAC("SAST_IAC"),
    DAST("DAST"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    COVERAGE_FUZZING("COVERAGE_FUZZING"),
    API_FUZZING("API_FUZZING"),
    CLUSTER_IMAGE_SCANNING("CLUSTER_IMAGE_SCANNING"),
    BUSINESS_LOGIC("BUSINESS_LOGIC"),
    SKILL_ANALYZER("SKILL_ANALYZER"),
    SECRET_DETECTION_PIPELINE_BASED("SECRET_DETECTION_PIPELINE_BASED"),
    CONTAINER_SCANNING_PIPELINE_BASED("CONTAINER_SCANNING_PIPELINE_BASED"),
    SECRET_DETECTION_SECRET_PUSH_PROTECTION("SECRET_DETECTION_SECRET_PUSH_PROTECTION"),
    CONTAINER_SCANNING_FOR_REGISTRY("CONTAINER_SCANNING_FOR_REGISTRY"),
    CONTAINER_SCANNING("CONTAINER_SCANNING"),
    SECRET_DETECTION("SECRET_DETECTION"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAnalyzerTypeForStatus> VALUE_INDEX =
            EnumUtils.index(GitLabAnalyzerTypeForStatus.class, GitLabAnalyzerTypeForStatus::value);

    private final String value;

    GitLabAnalyzerTypeForStatus(final String value) {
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
    public static GitLabAnalyzerTypeForStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
