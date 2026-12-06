package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyzerFilterInputBuilder {

    private GitLabAnalyzerTypeEnum analyzerType;
    private GitLabAnalyzerStatusEnum status;

    private GitLabAnalyzerFilterInputBuilder() {}

    public static GitLabAnalyzerFilterInputBuilder builder() {
        return new GitLabAnalyzerFilterInputBuilder();
    }

    public static GitLabAnalyzerFilterInputBuilder builder(final GitLabAnalyzerFilterInput from) {
        return new GitLabAnalyzerFilterInputBuilder()
                .analyzerType(from.analyzerType())
                .status(from.status());
    }

    public GitLabAnalyzerFilterInputBuilder analyzerType(final GitLabAnalyzerTypeEnum analyzerType) {
        this.analyzerType = analyzerType;
        return this;
    }

    public GitLabAnalyzerFilterInputBuilder status(final GitLabAnalyzerStatusEnum status) {
        this.status = status;
        return this;
    }

    public GitLabAnalyzerFilterInput build() {
        return new GitLabAnalyzerFilterInput(analyzerType, status);
    }
}
