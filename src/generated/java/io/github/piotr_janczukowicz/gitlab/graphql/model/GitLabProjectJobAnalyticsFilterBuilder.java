package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectJobAnalyticsFilterBuilder {

    private String nameSearch;
    private GitLabCiJobAnalyticsSort sort;
    private GitLabCiPipelineSources source;
    private String ref;
    private Instant fromTime;
    private Instant toTime;

    private GitLabProjectJobAnalyticsFilterBuilder() {}

    public static GitLabProjectJobAnalyticsFilterBuilder builder() {
        return new GitLabProjectJobAnalyticsFilterBuilder();
    }

    public static GitLabProjectJobAnalyticsFilterBuilder builder(final GitLabProjectJobAnalyticsFilter from) {
        return new GitLabProjectJobAnalyticsFilterBuilder()
                .nameSearch(from.nameSearch())
                .sort(from.sort())
                .source(from.source())
                .ref(from.ref())
                .fromTime(from.fromTime())
                .toTime(from.toTime());
    }

    public GitLabProjectJobAnalyticsFilterBuilder nameSearch(final String nameSearch) {
        this.nameSearch = nameSearch;
        return this;
    }

    public GitLabProjectJobAnalyticsFilterBuilder sort(final GitLabCiJobAnalyticsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectJobAnalyticsFilterBuilder source(final GitLabCiPipelineSources source) {
        this.source = source;
        return this;
    }

    public GitLabProjectJobAnalyticsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectJobAnalyticsFilterBuilder fromTime(final Instant fromTime) {
        this.fromTime = fromTime;
        return this;
    }

    public GitLabProjectJobAnalyticsFilterBuilder toTime(final Instant toTime) {
        this.toTime = toTime;
        return this;
    }

    public GitLabProjectJobAnalyticsFilter build() {
        return new GitLabProjectJobAnalyticsFilter(nameSearch, sort, source, ref, fromTime, toTime);
    }
}
