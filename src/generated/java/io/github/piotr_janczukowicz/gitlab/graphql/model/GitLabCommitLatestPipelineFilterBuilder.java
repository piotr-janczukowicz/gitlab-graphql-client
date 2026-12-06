package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitLatestPipelineFilterBuilder {

    private String ref;

    private GitLabCommitLatestPipelineFilterBuilder() {}

    public static GitLabCommitLatestPipelineFilterBuilder builder() {
        return new GitLabCommitLatestPipelineFilterBuilder();
    }

    public static GitLabCommitLatestPipelineFilterBuilder builder(final GitLabCommitLatestPipelineFilter from) {
        return new GitLabCommitLatestPipelineFilterBuilder()
                .ref(from.ref());
    }

    public GitLabCommitLatestPipelineFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCommitLatestPipelineFilter build() {
        return new GitLabCommitLatestPipelineFilter(ref);
    }
}
