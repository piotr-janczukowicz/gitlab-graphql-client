package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabTriageAndRemediationFlowStatus {
    @Experimental
    AVAILABLE("AVAILABLE"),
    @Experimental
    FLOW_NOT_ENABLED("FLOW_NOT_ENABLED"),
    @Experimental
    FLOW_UNAVAILABLE("FLOW_UNAVAILABLE"),
    @Experimental
    FOUNDATIONAL_FLOWS_DISABLED("FOUNDATIONAL_FLOWS_DISABLED"),
    @Experimental
    NOT_APPLICABLE("NOT_APPLICABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabTriageAndRemediationFlowStatus> VALUE_INDEX =
            EnumUtils.index(GitLabTriageAndRemediationFlowStatus.class, GitLabTriageAndRemediationFlowStatus::value);

    private final String value;

    GitLabTriageAndRemediationFlowStatus(final String value) {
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
    public static GitLabTriageAndRemediationFlowStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
