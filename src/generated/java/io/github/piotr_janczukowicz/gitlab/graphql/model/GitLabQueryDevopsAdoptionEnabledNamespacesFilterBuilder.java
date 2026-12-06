package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder {

    private String displayNamespaceId;

    private GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder() {}

    public static GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder builder() {
        return new GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder();
    }

    public static GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder builder(final GitLabQueryDevopsAdoptionEnabledNamespacesFilter from) {
        return new GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder()
                .displayNamespaceId(from.displayNamespaceId());
    }

    public GitLabQueryDevopsAdoptionEnabledNamespacesFilterBuilder displayNamespaceId(final String displayNamespaceId) {
        this.displayNamespaceId = displayNamespaceId;
        return this;
    }

    public GitLabQueryDevopsAdoptionEnabledNamespacesFilter build() {
        return new GitLabQueryDevopsAdoptionEnabledNamespacesFilter(displayNamespaceId);
    }
}
