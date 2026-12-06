package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabPolicyType {
    APPROVAL_POLICY("APPROVAL_POLICY"),
    SCAN_EXECUTION_POLICY("SCAN_EXECUTION_POLICY"),
    PIPELINE_EXECUTION_POLICY("PIPELINE_EXECUTION_POLICY"),
    PIPELINE_EXECUTION_SCHEDULE_POLICY("PIPELINE_EXECUTION_SCHEDULE_POLICY"),
    VULNERABILITY_MANAGEMENT_POLICY("VULNERABILITY_MANAGEMENT_POLICY"),
    @Experimental
    DEPENDENCY_FIREWALL_POLICY("DEPENDENCY_FIREWALL_POLICY");

    private static final EnumUtils.ValueIndex<GitLabPolicyType> VALUE_INDEX =
            EnumUtils.index(GitLabPolicyType.class, GitLabPolicyType::value);

    private final String value;

    GitLabPolicyType(final String value) {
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
    public static GitLabPolicyType of(final String value) {
        return VALUE_INDEX.require(value, "policy type");
    }
}
