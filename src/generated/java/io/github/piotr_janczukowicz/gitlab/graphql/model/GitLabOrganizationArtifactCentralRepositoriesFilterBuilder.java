package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrganizationArtifactCentralRepositoriesFilterBuilder {

    private GitLabArtifactCentralRepositoryFormat format;
    private List<GitLabArtifactCentralRepositoryFormat> formats;
    private GitLabArtifactCentralRepositoryKind kind;
    private List<GitLabArtifactCentralRepositoryKind> kinds;
    private GitLabArtifactCentralRepositorySort sort;

    private GitLabOrganizationArtifactCentralRepositoriesFilterBuilder() {}

    public static GitLabOrganizationArtifactCentralRepositoriesFilterBuilder builder() {
        return new GitLabOrganizationArtifactCentralRepositoriesFilterBuilder();
    }

    public static GitLabOrganizationArtifactCentralRepositoriesFilterBuilder builder(final GitLabOrganizationArtifactCentralRepositoriesFilter from) {
        return new GitLabOrganizationArtifactCentralRepositoriesFilterBuilder()
                .format(from.format())
                .formats(from.formats())
                .kind(from.kind())
                .kinds(from.kinds())
                .sort(from.sort());
    }

    public GitLabOrganizationArtifactCentralRepositoriesFilterBuilder format(final GitLabArtifactCentralRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabOrganizationArtifactCentralRepositoriesFilterBuilder formats(final List<GitLabArtifactCentralRepositoryFormat> formats) {
        this.formats = formats;
        return this;
    }

    public GitLabOrganizationArtifactCentralRepositoriesFilterBuilder kind(final GitLabArtifactCentralRepositoryKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabOrganizationArtifactCentralRepositoriesFilterBuilder kinds(final List<GitLabArtifactCentralRepositoryKind> kinds) {
        this.kinds = kinds;
        return this;
    }

    public GitLabOrganizationArtifactCentralRepositoriesFilterBuilder sort(final GitLabArtifactCentralRepositorySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrganizationArtifactCentralRepositoriesFilter build() {
        return new GitLabOrganizationArtifactCentralRepositoriesFilter(format, formats, kind, kinds, sort);
    }
}
