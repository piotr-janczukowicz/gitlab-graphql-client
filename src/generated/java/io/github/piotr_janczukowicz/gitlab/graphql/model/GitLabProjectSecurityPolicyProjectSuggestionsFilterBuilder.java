package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder {

    private Boolean onlyLinked;

    private GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder() {}

    public static GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder builder() {
        return new GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder();
    }

    public static GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder builder(final GitLabProjectSecurityPolicyProjectSuggestionsFilter from) {
        return new GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder()
                .onlyLinked(from.onlyLinked());
    }

    public GitLabProjectSecurityPolicyProjectSuggestionsFilterBuilder onlyLinked(final Boolean onlyLinked) {
        this.onlyLinked = onlyLinked;
        return this;
    }

    public GitLabProjectSecurityPolicyProjectSuggestionsFilter build() {
        return new GitLabProjectSecurityPolicyProjectSuggestionsFilter(onlyLinked);
    }
}
