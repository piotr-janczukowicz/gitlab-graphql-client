package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDependencyFirewallMonitoringReason {
    TOGGLE_OFF("TOGGLE_OFF"),
    TRIAL_ENDED("TRIAL_ENDED"),
    CREDITS_EXHAUSTED("CREDITS_EXHAUSTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDependencyFirewallMonitoringReason> VALUE_INDEX = EnumUtils.index(
            GitLabDependencyFirewallMonitoringReason.class, GitLabDependencyFirewallMonitoringReason::value);

    private final String value;

    GitLabDependencyFirewallMonitoringReason(final String value) {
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
    public static GitLabDependencyFirewallMonitoringReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
