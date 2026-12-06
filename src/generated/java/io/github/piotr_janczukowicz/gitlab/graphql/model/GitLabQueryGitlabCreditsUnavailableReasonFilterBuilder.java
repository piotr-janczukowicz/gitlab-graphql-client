package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder {

    private String namespaceId;

    private GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder() {}

    public static GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder builder() {
        return new GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder();
    }

    public static GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder builder(final GitLabQueryGitlabCreditsUnavailableReasonFilter from) {
        return new GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder()
                .namespaceId(from.namespaceId());
    }

    public GitLabQueryGitlabCreditsUnavailableReasonFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryGitlabCreditsUnavailableReasonFilter build() {
        return new GitLabQueryGitlabCreditsUnavailableReasonFilter(namespaceId);
    }
}
