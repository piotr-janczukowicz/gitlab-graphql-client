package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMergeRequestRiskConfidenceTier {
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH("HIGH"),
    VERY_HIGH("VERY_HIGH"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeRequestRiskConfidenceTier> VALUE_INDEX =
            EnumUtils.index(GitLabMergeRequestRiskConfidenceTier.class, GitLabMergeRequestRiskConfidenceTier::value);

    private final String value;

    GitLabMergeRequestRiskConfidenceTier(final String value) {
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
    public static GitLabMergeRequestRiskConfidenceTier of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
