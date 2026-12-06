package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabQueryPackageMetadataAdvisoriesFilterBuilder {

    private Instant createdAfter;
    private Instant updatedAfter;

    private GitLabQueryPackageMetadataAdvisoriesFilterBuilder() {}

    public static GitLabQueryPackageMetadataAdvisoriesFilterBuilder builder() {
        return new GitLabQueryPackageMetadataAdvisoriesFilterBuilder();
    }

    public static GitLabQueryPackageMetadataAdvisoriesFilterBuilder builder(final GitLabQueryPackageMetadataAdvisoriesFilter from) {
        return new GitLabQueryPackageMetadataAdvisoriesFilterBuilder()
                .createdAfter(from.createdAfter())
                .updatedAfter(from.updatedAfter());
    }

    public GitLabQueryPackageMetadataAdvisoriesFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabQueryPackageMetadataAdvisoriesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabQueryPackageMetadataAdvisoriesFilter build() {
        return new GitLabQueryPackageMetadataAdvisoriesFilter(createdAfter, updatedAfter);
    }
}
