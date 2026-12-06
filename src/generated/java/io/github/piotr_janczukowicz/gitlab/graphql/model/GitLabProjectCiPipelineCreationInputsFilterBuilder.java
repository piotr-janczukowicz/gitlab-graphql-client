package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiPipelineCreationInputsFilterBuilder {

    private Boolean failOnCacheMiss;

    private GitLabProjectCiPipelineCreationInputsFilterBuilder() {}

    public static GitLabProjectCiPipelineCreationInputsFilterBuilder builder() {
        return new GitLabProjectCiPipelineCreationInputsFilterBuilder();
    }

    public static GitLabProjectCiPipelineCreationInputsFilterBuilder builder(final GitLabProjectCiPipelineCreationInputsFilter from) {
        return new GitLabProjectCiPipelineCreationInputsFilterBuilder()
                .failOnCacheMiss(from.failOnCacheMiss());
    }

    public GitLabProjectCiPipelineCreationInputsFilterBuilder failOnCacheMiss(final Boolean failOnCacheMiss) {
        this.failOnCacheMiss = failOnCacheMiss;
        return this;
    }

    public GitLabProjectCiPipelineCreationInputsFilter build() {
        return new GitLabProjectCiPipelineCreationInputsFilter(failOnCacheMiss);
    }
}
