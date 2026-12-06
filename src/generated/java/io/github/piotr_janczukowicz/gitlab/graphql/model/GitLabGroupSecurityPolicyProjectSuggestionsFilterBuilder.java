package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder {

    private Boolean onlyLinked;

    private GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder() {}

    public static GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder builder() {
        return new GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder();
    }

    public static GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder builder(final GitLabGroupSecurityPolicyProjectSuggestionsFilter from) {
        return new GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder()
                .onlyLinked(from.onlyLinked());
    }

    public GitLabGroupSecurityPolicyProjectSuggestionsFilterBuilder onlyLinked(final Boolean onlyLinked) {
        this.onlyLinked = onlyLinked;
        return this;
    }

    public GitLabGroupSecurityPolicyProjectSuggestionsFilter build() {
        return new GitLabGroupSecurityPolicyProjectSuggestionsFilter(onlyLinked);
    }
}
