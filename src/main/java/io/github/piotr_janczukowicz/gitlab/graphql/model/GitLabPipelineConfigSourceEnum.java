package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPipelineConfigSourceEnum {
    UNKNOWN_SOURCE("UNKNOWN_SOURCE"),
    REPOSITORY_SOURCE("REPOSITORY_SOURCE"),
    AUTO_DEVOPS_SOURCE("AUTO_DEVOPS_SOURCE"),
    WEBIDE_SOURCE("WEBIDE_SOURCE"),
    REMOTE_SOURCE("REMOTE_SOURCE"),
    EXTERNAL_PROJECT_SOURCE("EXTERNAL_PROJECT_SOURCE"),
    BRIDGE_SOURCE("BRIDGE_SOURCE"),
    PARAMETER_SOURCE("PARAMETER_SOURCE"),
    COMPLIANCE_SOURCE("COMPLIANCE_SOURCE"),
    SECURITY_POLICIES_DEFAULT_SOURCE("SECURITY_POLICIES_DEFAULT_SOURCE"),
    PIPELINE_EXECUTION_POLICY_FORCED("PIPELINE_EXECUTION_POLICY_FORCED"),
    SECURITY_SCAN_PROFILES_SOURCE("SECURITY_SCAN_PROFILES_SOURCE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPipelineConfigSourceEnum> VALUE_INDEX =
            EnumUtils.index(GitLabPipelineConfigSourceEnum.class, GitLabPipelineConfigSourceEnum::value);

    private final String value;

    GitLabPipelineConfigSourceEnum(final String value) {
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
    public static GitLabPipelineConfigSourceEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
