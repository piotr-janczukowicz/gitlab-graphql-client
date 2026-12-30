package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder {

    private GitLabArtifactCentralRole role;

    private GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder() {}

    public static GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder builder() {
        return new GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder();
    }

    public static GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder builder(final GitLabQueryArtifactCentralRoleGroupImportPreviewFilter from) {
        return new GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder()
                .role(from.role());
    }

    public GitLabQueryArtifactCentralRoleGroupImportPreviewFilterBuilder role(final GitLabArtifactCentralRole role) {
        this.role = role;
        return this;
    }

    public GitLabQueryArtifactCentralRoleGroupImportPreviewFilter build() {
        return new GitLabQueryArtifactCentralRoleGroupImportPreviewFilter(role);
    }
}
