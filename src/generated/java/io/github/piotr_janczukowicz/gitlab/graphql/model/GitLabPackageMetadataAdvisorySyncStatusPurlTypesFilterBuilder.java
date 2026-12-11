package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder {

    private List<GitLabPackageMetadataAdvisorySyncState> status;

    private GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder() {}

    public static GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder builder() {
        return new GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder();
    }

    public static GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder builder(final GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter from) {
        return new GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder()
                .status(from.status());
    }

    public GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder status(final List<GitLabPackageMetadataAdvisorySyncState> status) {
        this.status = status;
        return this;
    }

    public GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter build() {
        return new GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter(status);
    }
}
