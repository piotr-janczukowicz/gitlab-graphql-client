package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationArtifactRegistryRepositoriesFilter(
        @Experimental @Nullable GitLabArtifactRegistryRepositoryFormat format,
        @Experimental @Nullable List<GitLabArtifactRegistryRepositoryFormat> formats,
        @Experimental @Nullable GitLabArtifactRegistryRepositoryKind kind,
        @Experimental @Nullable List<GitLabArtifactRegistryRepositoryKind> kinds,
        @Experimental @Nullable GitLabArtifactRegistryRepositorySort sort) {
    public GitLabOrganizationArtifactRegistryRepositoriesFilter {
        formats = ListUtils.copy(formats);
        kinds = ListUtils.copy(kinds);
    }
}
