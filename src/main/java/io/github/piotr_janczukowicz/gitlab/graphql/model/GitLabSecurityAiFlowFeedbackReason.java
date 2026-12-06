package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecurityAiFlowFeedbackReason {
    VERDICT_WRONG("VERDICT_WRONG"),
    IGNORED_DATA_FLOW("IGNORED_DATA_FLOW"),
    EXPLANATION_INACCURATE("EXPLANATION_INACCURATE"),
    CONFIDENCE_MISCALIBRATED("CONFIDENCE_MISCALIBRATED"),
    OTHER("OTHER");

    private static final EnumUtils.ValueIndex<GitLabSecurityAiFlowFeedbackReason> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityAiFlowFeedbackReason.class, GitLabSecurityAiFlowFeedbackReason::value);

    private final String value;

    GitLabSecurityAiFlowFeedbackReason(final String value) {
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
    public static GitLabSecurityAiFlowFeedbackReason of(final String value) {
        return VALUE_INDEX.require(value, "security ai flow feedback reason");
    }
}
