package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAlertManagementHttpIntegrationsFilterBuilder {

    private String id;
    private List<GitLabAlertManagementIntegrationType> types;

    private GitLabProjectAlertManagementHttpIntegrationsFilterBuilder() {}

    public static GitLabProjectAlertManagementHttpIntegrationsFilterBuilder builder() {
        return new GitLabProjectAlertManagementHttpIntegrationsFilterBuilder();
    }

    public static GitLabProjectAlertManagementHttpIntegrationsFilterBuilder builder(final GitLabProjectAlertManagementHttpIntegrationsFilter from) {
        return new GitLabProjectAlertManagementHttpIntegrationsFilterBuilder()
                .id(from.id())
                .types(from.types());
    }

    public GitLabProjectAlertManagementHttpIntegrationsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectAlertManagementHttpIntegrationsFilterBuilder types(final List<GitLabAlertManagementIntegrationType> types) {
        this.types = types;
        return this;
    }

    public GitLabProjectAlertManagementHttpIntegrationsFilter build() {
        return new GitLabProjectAlertManagementHttpIntegrationsFilter(id, types);
    }
}
