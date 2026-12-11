package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationArtifactRegistryRepositoriesFilter(
        @Experimental @Nullable GitLabArtifactCentralRepositoryFormat format,
        @Experimental @Nullable List<GitLabArtifactCentralRepositoryFormat> formats,
        @Experimental @Nullable GitLabArtifactCentralRepositoryKind kind,
        @Experimental @Nullable List<GitLabArtifactCentralRepositoryKind> kinds,
        @Experimental @Nullable GitLabArtifactCentralRepositorySort sort) {
    public GitLabOrganizationArtifactRegistryRepositoriesFilter {
        formats = ListUtils.copy(formats);
        kinds = ListUtils.copy(kinds);
    }
}
