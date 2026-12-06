package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryTrialUsageFilterBuilder {

    private String namespacePath;
    private String organizationId;

    private GitLabQueryTrialUsageFilterBuilder() {}

    public static GitLabQueryTrialUsageFilterBuilder builder() {
        return new GitLabQueryTrialUsageFilterBuilder();
    }

    public static GitLabQueryTrialUsageFilterBuilder builder(final GitLabQueryTrialUsageFilter from) {
        return new GitLabQueryTrialUsageFilterBuilder()
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId());
    }

    public GitLabQueryTrialUsageFilterBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabQueryTrialUsageFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabQueryTrialUsageFilter build() {
        return new GitLabQueryTrialUsageFilter(namespacePath, organizationId);
    }
}
