package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder {

    private GitLabArtifactRegistryRepositoryFormat format;
    private List<GitLabArtifactRegistryRepositoryFormat> formats;
    private GitLabArtifactRegistryRepositoryKind kind;
    private List<GitLabArtifactRegistryRepositoryKind> kinds;
    private GitLabArtifactRegistryRepositorySort sort;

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

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder format(final GitLabArtifactRegistryRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder formats(final List<GitLabArtifactRegistryRepositoryFormat> formats) {
        this.formats = formats;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder kind(final GitLabArtifactRegistryRepositoryKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder kinds(final List<GitLabArtifactRegistryRepositoryKind> kinds) {
        this.kinds = kinds;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilterBuilder sort(final GitLabArtifactRegistryRepositorySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrganizationArtifactRegistryRepositoriesFilter build() {
        return new GitLabOrganizationArtifactRegistryRepositoriesFilter(format, formats, kind, kinds, sort);
    }
}
