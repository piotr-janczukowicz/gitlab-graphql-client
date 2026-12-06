package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder {

    private String granularity;
    private Instant origin;

    private GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder() {}

    public static GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder builder() {
        return new GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder();
    }

    public static GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder builder(final GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter from) {
        return new GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder()
                .granularity(from.granularity())
                .origin(from.origin());
    }

    public GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder granularity(final String granularity) {
        this.granularity = granularity;
        return this;
    }

    public GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder origin(final Instant origin) {
        this.origin = origin;
        return this;
    }

    public GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter build() {
        return new GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilter(granularity, origin);
    }
}
