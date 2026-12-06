package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabPipelineAnalyticsJobStatus {
    ANY("ANY"),
    FAILED("FAILED"),
    SUCCESS("SUCCESS"),
    OTHER("OTHER");

    private static final EnumUtils.ValueIndex<GitLabPipelineAnalyticsJobStatus> VALUE_INDEX =
            EnumUtils.index(GitLabPipelineAnalyticsJobStatus.class, GitLabPipelineAnalyticsJobStatus::value);

    private final String value;

    GitLabPipelineAnalyticsJobStatus(final String value) {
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
    public static GitLabPipelineAnalyticsJobStatus of(final String value) {
        return VALUE_INDEX.require(value, "pipeline analytics job status");
    }
}
