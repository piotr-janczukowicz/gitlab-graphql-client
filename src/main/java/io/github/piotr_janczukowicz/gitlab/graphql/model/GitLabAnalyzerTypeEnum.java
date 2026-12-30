package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAnalyzerTypeEnum {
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
    SECRET_DETECTION("SECRET_DETECTION");

    private static final EnumUtils.ValueIndex<GitLabAnalyzerTypeEnum> VALUE_INDEX =
            EnumUtils.index(GitLabAnalyzerTypeEnum.class, GitLabAnalyzerTypeEnum::value);

    private final String value;

    GitLabAnalyzerTypeEnum(final String value) {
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
    public static GitLabAnalyzerTypeEnum of(final String value) {
        return VALUE_INDEX.require(value, "analyzer type enum");
    }
}
