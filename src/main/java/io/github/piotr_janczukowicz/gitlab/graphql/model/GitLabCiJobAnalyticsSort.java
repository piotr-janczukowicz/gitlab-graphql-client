package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiJobAnalyticsSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    STAGE_NAME_ASC("STAGE_NAME_ASC"),
    STAGE_NAME_DESC("STAGE_NAME_DESC"),
    MEAN_DURATION_ASC("MEAN_DURATION_ASC"),
    MEAN_DURATION_DESC("MEAN_DURATION_DESC"),
    P50_DURATION_ASC("P50_DURATION_ASC"),
    P50_DURATION_DESC("P50_DURATION_DESC"),
    P75_DURATION_ASC("P75_DURATION_ASC"),
    P75_DURATION_DESC("P75_DURATION_DESC"),
    P90_DURATION_ASC("P90_DURATION_ASC"),
    P90_DURATION_DESC("P90_DURATION_DESC"),
    P95_DURATION_ASC("P95_DURATION_ASC"),
    P95_DURATION_DESC("P95_DURATION_DESC"),
    P99_DURATION_ASC("P99_DURATION_ASC"),
    P99_DURATION_DESC("P99_DURATION_DESC"),
    SUCCESS_RATE_ASC("SUCCESS_RATE_ASC"),
    SUCCESS_RATE_DESC("SUCCESS_RATE_DESC"),
    FAILED_RATE_ASC("FAILED_RATE_ASC"),
    FAILED_RATE_DESC("FAILED_RATE_DESC"),
    CANCELED_RATE_ASC("CANCELED_RATE_ASC"),
    CANCELED_RATE_DESC("CANCELED_RATE_DESC");

    private static final EnumUtils.ValueIndex<GitLabCiJobAnalyticsSort> VALUE_INDEX =
            EnumUtils.index(GitLabCiJobAnalyticsSort.class, GitLabCiJobAnalyticsSort::value);

    private final String value;

    GitLabCiJobAnalyticsSort(final String value) {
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
    public static GitLabCiJobAnalyticsSort of(final String value) {
        return VALUE_INDEX.require(value, "ci job analytics sort");
    }
}
