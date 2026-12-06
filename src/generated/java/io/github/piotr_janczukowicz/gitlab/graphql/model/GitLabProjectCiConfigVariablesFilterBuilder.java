package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiConfigVariablesFilterBuilder {

    private Boolean failOnCacheMiss;

    private GitLabProjectCiConfigVariablesFilterBuilder() {}

    public static GitLabProjectCiConfigVariablesFilterBuilder builder() {
        return new GitLabProjectCiConfigVariablesFilterBuilder();
    }

    public static GitLabProjectCiConfigVariablesFilterBuilder builder(final GitLabProjectCiConfigVariablesFilter from) {
        return new GitLabProjectCiConfigVariablesFilterBuilder()
                .failOnCacheMiss(from.failOnCacheMiss());
    }

    public GitLabProjectCiConfigVariablesFilterBuilder failOnCacheMiss(final Boolean failOnCacheMiss) {
        this.failOnCacheMiss = failOnCacheMiss;
        return this;
    }

    public GitLabProjectCiConfigVariablesFilter build() {
        return new GitLabProjectCiConfigVariablesFilter(failOnCacheMiss);
    }
}
