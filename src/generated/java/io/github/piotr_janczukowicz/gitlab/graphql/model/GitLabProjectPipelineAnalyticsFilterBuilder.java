package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectPipelineAnalyticsFilterBuilder {

    private GitLabCiPipelineSources source;
    private String ref;
    private Instant fromTime;
    private Instant toTime;
    private List<String> subgroupFullPaths;
    private String nameSearch;

    private GitLabProjectPipelineAnalyticsFilterBuilder() {}

    public static GitLabProjectPipelineAnalyticsFilterBuilder builder() {
        return new GitLabProjectPipelineAnalyticsFilterBuilder();
    }

    public static GitLabProjectPipelineAnalyticsFilterBuilder builder(final GitLabProjectPipelineAnalyticsFilter from) {
        return new GitLabProjectPipelineAnalyticsFilterBuilder()
                .source(from.source())
                .ref(from.ref())
                .fromTime(from.fromTime())
                .toTime(from.toTime())
                .subgroupFullPaths(from.subgroupFullPaths())
                .nameSearch(from.nameSearch());
    }

    public GitLabProjectPipelineAnalyticsFilterBuilder source(final GitLabCiPipelineSources source) {
        this.source = source;
        return this;
    }

    public GitLabProjectPipelineAnalyticsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelineAnalyticsFilterBuilder fromTime(final Instant fromTime) {
        this.fromTime = fromTime;
        return this;
    }

    public GitLabProjectPipelineAnalyticsFilterBuilder toTime(final Instant toTime) {
        this.toTime = toTime;
        return this;
    }

    public GitLabProjectPipelineAnalyticsFilterBuilder subgroupFullPaths(final List<String> subgroupFullPaths) {
        this.subgroupFullPaths = subgroupFullPaths;
        return this;
    }

    public GitLabProjectPipelineAnalyticsFilterBuilder nameSearch(final String nameSearch) {
        this.nameSearch = nameSearch;
        return this;
    }

    public GitLabProjectPipelineAnalyticsFilter build() {
        return new GitLabProjectPipelineAnalyticsFilter(source, ref, fromTime, toTime, subgroupFullPaths, nameSearch);
    }
}
