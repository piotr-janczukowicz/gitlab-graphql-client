package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDoraMetricBucketingInterval {
    ALL("ALL"),
    MONTHLY("MONTHLY"),
    DAILY("DAILY");

    private static final EnumUtils.ValueIndex<GitLabDoraMetricBucketingInterval> VALUE_INDEX =
            EnumUtils.index(GitLabDoraMetricBucketingInterval.class, GitLabDoraMetricBucketingInterval::value);

    private final String value;

    GitLabDoraMetricBucketingInterval(final String value) {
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
    public static GitLabDoraMetricBucketingInterval of(final String value) {
        return VALUE_INDEX.require(value, "dora metric bucketing interval");
    }
}
