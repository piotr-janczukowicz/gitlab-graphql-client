package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecurityAiFlowFeedbackSentiment {
    AGREE("AGREE"),
    DISAGREE("DISAGREE");

    private static final EnumUtils.ValueIndex<GitLabSecurityAiFlowFeedbackSentiment> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityAiFlowFeedbackSentiment.class, GitLabSecurityAiFlowFeedbackSentiment::value);

    private final String value;

    GitLabSecurityAiFlowFeedbackSentiment(final String value) {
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
    public static GitLabSecurityAiFlowFeedbackSentiment of(final String value) {
        return VALUE_INDEX.require(value, "security ai flow feedback sentiment");
    }
}
