package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDependencyFirewallRuleType {
    LICENSE("LICENSE"),
    MALICIOUS("MALICIOUS"),
    @Experimental
    AGE("AGE"),
    RISK_SEVERITY("RISK_SEVERITY"),
    PACKAGE_VERSION("PACKAGE_VERSION"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDependencyFirewallRuleType> VALUE_INDEX =
            EnumUtils.index(GitLabDependencyFirewallRuleType.class, GitLabDependencyFirewallRuleType::value);

    private final String value;

    GitLabDependencyFirewallRuleType(final String value) {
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
    public static GitLabDependencyFirewallRuleType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
