package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineCountsFilterBuilder {

    private String ref;
    private String sha;
    private String source;

    private GitLabProjectPipelineCountsFilterBuilder() {}

    public static GitLabProjectPipelineCountsFilterBuilder builder() {
        return new GitLabProjectPipelineCountsFilterBuilder();
    }

    public static GitLabProjectPipelineCountsFilterBuilder builder(final GitLabProjectPipelineCountsFilter from) {
        return new GitLabProjectPipelineCountsFilterBuilder()
                .ref(from.ref())
                .sha(from.sha())
                .source(from.source());
    }

    public GitLabProjectPipelineCountsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelineCountsFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectPipelineCountsFilterBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabProjectPipelineCountsFilter build() {
        return new GitLabProjectPipelineCountsFilter(ref, sha, source);
    }
}
