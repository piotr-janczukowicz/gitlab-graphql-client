package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryGitlabCreditsAvailableFilterBuilder {

    private String namespaceId;

    private GitLabQueryGitlabCreditsAvailableFilterBuilder() {}

    public static GitLabQueryGitlabCreditsAvailableFilterBuilder builder() {
        return new GitLabQueryGitlabCreditsAvailableFilterBuilder();
    }

    public static GitLabQueryGitlabCreditsAvailableFilterBuilder builder(final GitLabQueryGitlabCreditsAvailableFilter from) {
        return new GitLabQueryGitlabCreditsAvailableFilterBuilder()
                .namespaceId(from.namespaceId());
    }

    public GitLabQueryGitlabCreditsAvailableFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryGitlabCreditsAvailableFilter build() {
        return new GitLabQueryGitlabCreditsAvailableFilter(namespaceId);
    }
}
