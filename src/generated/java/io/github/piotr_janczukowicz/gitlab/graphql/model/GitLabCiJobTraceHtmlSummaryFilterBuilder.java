package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobTraceHtmlSummaryFilterBuilder {

    private Integer lastLines;

    private GitLabCiJobTraceHtmlSummaryFilterBuilder() {}

    public static GitLabCiJobTraceHtmlSummaryFilterBuilder builder() {
        return new GitLabCiJobTraceHtmlSummaryFilterBuilder();
    }

    public static GitLabCiJobTraceHtmlSummaryFilterBuilder builder(final GitLabCiJobTraceHtmlSummaryFilter from) {
        return new GitLabCiJobTraceHtmlSummaryFilterBuilder()
                .lastLines(from.lastLines());
    }

    public GitLabCiJobTraceHtmlSummaryFilterBuilder lastLines(final Integer lastLines) {
        this.lastLines = lastLines;
        return this;
    }

    public GitLabCiJobTraceHtmlSummaryFilter build() {
        return new GitLabCiJobTraceHtmlSummaryFilter(lastLines);
    }
}
