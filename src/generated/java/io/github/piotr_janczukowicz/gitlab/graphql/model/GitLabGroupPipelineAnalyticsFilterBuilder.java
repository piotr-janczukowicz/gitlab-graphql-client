package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupPipelineAnalyticsFilterBuilder {

    private GitLabCiPipelineSources source;
    private String ref;
    private Instant fromTime;
    private Instant toTime;
    private List<String> subgroupFullPaths;
    private String nameSearch;

    private GitLabGroupPipelineAnalyticsFilterBuilder() {}

    public static GitLabGroupPipelineAnalyticsFilterBuilder builder() {
        return new GitLabGroupPipelineAnalyticsFilterBuilder();
    }

    public static GitLabGroupPipelineAnalyticsFilterBuilder builder(final GitLabGroupPipelineAnalyticsFilter from) {
        return new GitLabGroupPipelineAnalyticsFilterBuilder()
                .source(from.source())
                .ref(from.ref())
                .fromTime(from.fromTime())
                .toTime(from.toTime())
                .subgroupFullPaths(from.subgroupFullPaths())
                .nameSearch(from.nameSearch());
    }

    public GitLabGroupPipelineAnalyticsFilterBuilder source(final GitLabCiPipelineSources source) {
        this.source = source;
        return this;
    }

    public GitLabGroupPipelineAnalyticsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabGroupPipelineAnalyticsFilterBuilder fromTime(final Instant fromTime) {
        this.fromTime = fromTime;
        return this;
    }

    public GitLabGroupPipelineAnalyticsFilterBuilder toTime(final Instant toTime) {
        this.toTime = toTime;
        return this;
    }

    public GitLabGroupPipelineAnalyticsFilterBuilder subgroupFullPaths(final List<String> subgroupFullPaths) {
        this.subgroupFullPaths = subgroupFullPaths;
        return this;
    }

    public GitLabGroupPipelineAnalyticsFilterBuilder nameSearch(final String nameSearch) {
        this.nameSearch = nameSearch;
        return this;
    }

    public GitLabGroupPipelineAnalyticsFilter build() {
        return new GitLabGroupPipelineAnalyticsFilter(source, ref, fromTime, toTime, subgroupFullPaths, nameSearch);
    }
}
