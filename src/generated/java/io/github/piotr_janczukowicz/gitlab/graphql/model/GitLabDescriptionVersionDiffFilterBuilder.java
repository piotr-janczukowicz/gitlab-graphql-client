package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDescriptionVersionDiffFilterBuilder {

    private String versionId;

    private GitLabDescriptionVersionDiffFilterBuilder() {}

    public static GitLabDescriptionVersionDiffFilterBuilder builder() {
        return new GitLabDescriptionVersionDiffFilterBuilder();
    }

    public static GitLabDescriptionVersionDiffFilterBuilder builder(final GitLabDescriptionVersionDiffFilter from) {
        return new GitLabDescriptionVersionDiffFilterBuilder()
                .versionId(from.versionId());
    }

    public GitLabDescriptionVersionDiffFilterBuilder versionId(final String versionId) {
        this.versionId = versionId;
        return this;
    }

    public GitLabDescriptionVersionDiffFilter build() {
        return new GitLabDescriptionVersionDiffFilter(versionId);
    }
}
