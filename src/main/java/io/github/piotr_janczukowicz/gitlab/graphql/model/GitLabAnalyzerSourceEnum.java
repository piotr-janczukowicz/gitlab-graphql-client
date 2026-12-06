package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAnalyzerSourceEnum {
    SCAN_EXECUTION_POLICY("SCAN_EXECUTION_POLICY"),
    PIPELINE_EXECUTION_POLICY("PIPELINE_EXECUTION_POLICY"),
    SECURITY_SCAN_PROFILES("SECURITY_SCAN_PROFILES"),
    PIPELINE_EXECUTION_POLICY_SCHEDULE("PIPELINE_EXECUTION_POLICY_SCHEDULE"),
    SECURITY_ORCHESTRATION_POLICY("SECURITY_ORCHESTRATION_POLICY"),
    ON_DEMAND_DAST_SCAN("ON_DEMAND_DAST_SCAN"),
    ON_DEMAND_DAST_VALIDATION("ON_DEMAND_DAST_VALIDATION"),
    YML("YML"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAnalyzerSourceEnum> VALUE_INDEX =
            EnumUtils.index(GitLabAnalyzerSourceEnum.class, GitLabAnalyzerSourceEnum::value);

    private final String value;

    GitLabAnalyzerSourceEnum(final String value) {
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
    public static GitLabAnalyzerSourceEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
