package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMergeRequestRiskAssessmentStatus {
    PENDING("PENDING"),
    QUEUED("QUEUED"),
    COMPLETE("COMPLETE"),
    FAILED("FAILED"),
    SCORING("SCORING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeRequestRiskAssessmentStatus> VALUE_INDEX = EnumUtils.index(
            GitLabMergeRequestRiskAssessmentStatus.class, GitLabMergeRequestRiskAssessmentStatus::value);

    private final String value;

    GitLabMergeRequestRiskAssessmentStatus(final String value) {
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
    public static GitLabMergeRequestRiskAssessmentStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
