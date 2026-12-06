package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAlertManagementIntegrationsFilterBuilder {

    private String id;

    private GitLabProjectAlertManagementIntegrationsFilterBuilder() {}

    public static GitLabProjectAlertManagementIntegrationsFilterBuilder builder() {
        return new GitLabProjectAlertManagementIntegrationsFilterBuilder();
    }

    public static GitLabProjectAlertManagementIntegrationsFilterBuilder builder(final GitLabProjectAlertManagementIntegrationsFilter from) {
        return new GitLabProjectAlertManagementIntegrationsFilterBuilder()
                .id(from.id());
    }

    public GitLabProjectAlertManagementIntegrationsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectAlertManagementIntegrationsFilter build() {
        return new GitLabProjectAlertManagementIntegrationsFilter(id);
    }
}
