package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAvailableDeployKeysFilterBuilder {

    private String titleQuery;

    private GitLabProjectAvailableDeployKeysFilterBuilder() {}

    public static GitLabProjectAvailableDeployKeysFilterBuilder builder() {
        return new GitLabProjectAvailableDeployKeysFilterBuilder();
    }

    public static GitLabProjectAvailableDeployKeysFilterBuilder builder(final GitLabProjectAvailableDeployKeysFilter from) {
        return new GitLabProjectAvailableDeployKeysFilterBuilder()
                .titleQuery(from.titleQuery());
    }

    public GitLabProjectAvailableDeployKeysFilterBuilder titleQuery(final String titleQuery) {
        this.titleQuery = titleQuery;
        return this;
    }

    public GitLabProjectAvailableDeployKeysFilter build() {
        return new GitLabProjectAvailableDeployKeysFilter(titleQuery);
    }
}
