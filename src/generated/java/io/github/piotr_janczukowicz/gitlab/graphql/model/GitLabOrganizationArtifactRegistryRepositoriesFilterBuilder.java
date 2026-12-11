package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder {

    private GitLabArtifactCentralRepositoryFormat format;
    private List<GitLabArtifactCentralRepositoryFormat> formats;
    private GitLabArtifactCentralRepositoryKind kind;
    private List<GitLabArtifactCentralRepositoryKind> kinds;
    private GitLabArtifactCentralRepositorySort sort;

    private GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder() {}

    public static GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder builder() {
        return new GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder();
    }

    public static GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder builder(final GitLabOrganizationArtifactRegistryRepositoriesFilter from) {
        return new GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder()
                .format(from.format())
                .formats(from.formats())
                .kind(from.kind())
                .kinds(from.kinds())
                .sort(from.sort());
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder format(final GitLabArtifactCentralRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder formats(final List<GitLabArtifactCentralRepositoryFormat> formats) {
        this.formats = formats;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder kind(final GitLabArtifactCentralRepositoryKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder kinds(final List<GitLabArtifactCentralRepositoryKind> kinds) {
        this.kinds = kinds;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder sort(final GitLabArtifactCentralRepositorySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilter build() {
        return new GitLabOrganizationArtifactRegistryRepositoriesFilter(format, formats, kind, kinds, sort);
    }
}
