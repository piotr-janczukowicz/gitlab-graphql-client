package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityTrainingProvidersFilterBuilder {

    private Boolean onlyEnabled;

    private GitLabProjectSecurityTrainingProvidersFilterBuilder() {}

    public static GitLabProjectSecurityTrainingProvidersFilterBuilder builder() {
        return new GitLabProjectSecurityTrainingProvidersFilterBuilder();
    }

    public static GitLabProjectSecurityTrainingProvidersFilterBuilder builder(final GitLabProjectSecurityTrainingProvidersFilter from) {
        return new GitLabProjectSecurityTrainingProvidersFilterBuilder()
                .onlyEnabled(from.onlyEnabled());
    }

    public GitLabProjectSecurityTrainingProvidersFilterBuilder onlyEnabled(final Boolean onlyEnabled) {
        this.onlyEnabled = onlyEnabled;
        return this;
    }

    public GitLabProjectSecurityTrainingProvidersFilter build() {
        return new GitLabProjectSecurityTrainingProvidersFilter(onlyEnabled);
    }
}
