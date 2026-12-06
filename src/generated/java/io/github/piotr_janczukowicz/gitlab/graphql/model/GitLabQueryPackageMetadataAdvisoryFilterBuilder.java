package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryPackageMetadataAdvisoryFilterBuilder {

    private String id;
    private String identifier;

    private GitLabQueryPackageMetadataAdvisoryFilterBuilder() {}

    public static GitLabQueryPackageMetadataAdvisoryFilterBuilder builder() {
        return new GitLabQueryPackageMetadataAdvisoryFilterBuilder();
    }

    public static GitLabQueryPackageMetadataAdvisoryFilterBuilder builder(final GitLabQueryPackageMetadataAdvisoryFilter from) {
        return new GitLabQueryPackageMetadataAdvisoryFilterBuilder()
                .id(from.id())
                .identifier(from.identifier());
    }

    public GitLabQueryPackageMetadataAdvisoryFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryPackageMetadataAdvisoryFilterBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitLabQueryPackageMetadataAdvisoryFilter build() {
        return new GitLabQueryPackageMetadataAdvisoryFilter(id, identifier);
    }
}
