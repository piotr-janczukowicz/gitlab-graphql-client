package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabJobArtifactFileType {
    ARCHIVE("ARCHIVE"),
    METADATA("METADATA"),
    TRACE("TRACE"),
    JUNIT("JUNIT"),
    METRICS("METRICS"),
    METRICS_REFEREE("METRICS_REFEREE"),
    NETWORK_REFEREE("NETWORK_REFEREE"),
    DOTENV("DOTENV"),
    COBERTURA("COBERTURA"),
    JACOCO("JACOCO"),
    CLUSTER_APPLICATIONS("CLUSTER_APPLICATIONS"),
    LSIF("LSIF"),
    CYCLONEDX("CYCLONEDX"),
    ANNOTATIONS("ANNOTATIONS"),
    REPOSITORY_XRAY("REPOSITORY_XRAY"),
    SAST("SAST"),
    SECRET_DETECTION("SECRET_DETECTION"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    CONTAINER_SCANNING("CONTAINER_SCANNING"),
    CLUSTER_IMAGE_SCANNING("CLUSTER_IMAGE_SCANNING"),
    DAST("DAST"),
    LICENSE_SCANNING("LICENSE_SCANNING"),
    ACCESSIBILITY("ACCESSIBILITY"),
    CODEQUALITY("CODEQUALITY"),
    PERFORMANCE("PERFORMANCE"),
    BROWSER_PERFORMANCE("BROWSER_PERFORMANCE"),
    LOAD_PERFORMANCE("LOAD_PERFORMANCE"),
    TERRAFORM("TERRAFORM"),
    REQUIREMENTS("REQUIREMENTS"),
    REQUIREMENTS_V2("REQUIREMENTS_V2"),
    COVERAGE_FUZZING("COVERAGE_FUZZING"),
    API_FUZZING("API_FUZZING"),
    SARIF("SARIF"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabJobArtifactFileType> VALUE_INDEX =
            EnumUtils.index(GitLabJobArtifactFileType.class, GitLabJobArtifactFileType::value);

    private final String value;

    GitLabJobArtifactFileType(final String value) {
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
    public static GitLabJobArtifactFileType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
