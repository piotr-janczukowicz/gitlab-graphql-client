package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityTrainingUrlsFilterBuilder {

    private String filename;

    private GitLabProjectSecurityTrainingUrlsFilterBuilder() {}

    public static GitLabProjectSecurityTrainingUrlsFilterBuilder builder() {
        return new GitLabProjectSecurityTrainingUrlsFilterBuilder();
    }

    public static GitLabProjectSecurityTrainingUrlsFilterBuilder builder(final GitLabProjectSecurityTrainingUrlsFilter from) {
        return new GitLabProjectSecurityTrainingUrlsFilterBuilder()
                .filename(from.filename());
    }

    public GitLabProjectSecurityTrainingUrlsFilterBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabProjectSecurityTrainingUrlsFilter build() {
        return new GitLabProjectSecurityTrainingUrlsFilter(filename);
    }
}
