package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAvailableSecurityScanProfilesFilterBuilder {

    private GitLabSecurityScanProfileType type;
    private Boolean gitlabRecommended;

    private GitLabGroupAvailableSecurityScanProfilesFilterBuilder() {}

    public static GitLabGroupAvailableSecurityScanProfilesFilterBuilder builder() {
        return new GitLabGroupAvailableSecurityScanProfilesFilterBuilder();
    }

    public static GitLabGroupAvailableSecurityScanProfilesFilterBuilder builder(final GitLabGroupAvailableSecurityScanProfilesFilter from) {
        return new GitLabGroupAvailableSecurityScanProfilesFilterBuilder()
                .type(from.type())
                .gitlabRecommended(from.gitlabRecommended());
    }

    public GitLabGroupAvailableSecurityScanProfilesFilterBuilder type(final GitLabSecurityScanProfileType type) {
        this.type = type;
        return this;
    }

    public GitLabGroupAvailableSecurityScanProfilesFilterBuilder gitlabRecommended(final Boolean gitlabRecommended) {
        this.gitlabRecommended = gitlabRecommended;
        return this;
    }

    public GitLabGroupAvailableSecurityScanProfilesFilter build() {
        return new GitLabGroupAvailableSecurityScanProfilesFilter(type, gitlabRecommended);
    }
}
