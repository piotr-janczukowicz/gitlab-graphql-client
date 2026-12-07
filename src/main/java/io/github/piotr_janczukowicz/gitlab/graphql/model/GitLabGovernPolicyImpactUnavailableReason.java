package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabGovernPolicyImpactUnavailableReason {
    UNSUPPORTED_RULE_TYPE("UNSUPPORTED_RULE_TYPE"),
    MIXED_RULE_TYPES("MIXED_RULE_TYPES"),
    REGO_SCOPE("REGO_SCOPE"),
    SECURITY_ATTRIBUTE_SCOPE("SECURITY_ATTRIBUTE_SCOPE"),
    MULTI_DIMENSION_SCOPE("MULTI_DIMENSION_SCOPE"),
    EMPTY_SCOPE("EMPTY_SCOPE"),
    VIOLATION_DETAILS_UNAVAILABLE("VIOLATION_DETAILS_UNAVAILABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabGovernPolicyImpactUnavailableReason> VALUE_INDEX = EnumUtils.index(
            GitLabGovernPolicyImpactUnavailableReason.class, GitLabGovernPolicyImpactUnavailableReason::value);

    private final String value;

    GitLabGovernPolicyImpactUnavailableReason(final String value) {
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
    public static GitLabGovernPolicyImpactUnavailableReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
