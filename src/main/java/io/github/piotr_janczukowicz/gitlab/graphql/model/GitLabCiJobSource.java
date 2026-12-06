package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiJobSource {
    SCAN_EXECUTION_POLICY("SCAN_EXECUTION_POLICY"),
    PIPELINE_EXECUTION_POLICY("PIPELINE_EXECUTION_POLICY"),
    SECURITY_SCAN_PROFILES("SECURITY_SCAN_PROFILES"),
    UNKNOWN("UNKNOWN"),
    PUSH("PUSH"),
    WEB("WEB"),
    TRIGGER("TRIGGER"),
    SCHEDULE("SCHEDULE"),
    API("API"),
    EXTERNAL("EXTERNAL"),
    PIPELINE("PIPELINE"),
    CHAT("CHAT"),
    WEBIDE("WEBIDE"),
    MERGE_REQUEST_EVENT("MERGE_REQUEST_EVENT"),
    EXTERNAL_PULL_REQUEST_EVENT("EXTERNAL_PULL_REQUEST_EVENT"),
    PARENT_PIPELINE("PARENT_PIPELINE"),
    ONDEMAND_DAST_SCAN("ONDEMAND_DAST_SCAN"),
    ONDEMAND_DAST_VALIDATION("ONDEMAND_DAST_VALIDATION"),
    SECURITY_ORCHESTRATION_POLICY("SECURITY_ORCHESTRATION_POLICY"),
    CONTAINER_REGISTRY_PUSH("CONTAINER_REGISTRY_PUSH"),
    DUO_WORKFLOW("DUO_WORKFLOW"),
    PIPELINE_EXECUTION_POLICY_SCHEDULE("PIPELINE_EXECUTION_POLICY_SCHEDULE"),
    DEPENDENCY_MANAGEMENT_SECURITY_UPDATE("DEPENDENCY_MANAGEMENT_SECURITY_UPDATE");

    private static final EnumUtils.ValueIndex<GitLabCiJobSource> VALUE_INDEX =
            EnumUtils.index(GitLabCiJobSource.class, GitLabCiJobSource::value);

    private final String value;

    GitLabCiJobSource(final String value) {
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
    public static GitLabCiJobSource of(final String value) {
        return VALUE_INDEX.require(value, "ci job source");
    }
}
