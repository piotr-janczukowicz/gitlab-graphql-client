package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder {

    private String versionId;
    private List<String> versionIds;
    private String componentName;
    private GitLabCiCatalogResourceProjectUsageSort sort;

    private GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder() {}

    public static GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder builder() {
        return new GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder();
    }

    public static GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder builder(final GitLabCiCatalogResourceProjectComponentUsagesFilter from) {
        return new GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder()
                .versionId(from.versionId())
                .versionIds(from.versionIds())
                .componentName(from.componentName())
                .sort(from.sort());
    }

    public GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder versionId(final String versionId) {
        this.versionId = versionId;
        return this;
    }

    public GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder versionIds(final List<String> versionIds) {
        this.versionIds = versionIds;
        return this;
    }

    public GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder componentName(final String componentName) {
        this.componentName = componentName;
        return this;
    }

    public GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder sort(final GitLabCiCatalogResourceProjectUsageSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCiCatalogResourceProjectComponentUsagesFilter build() {
        return new GitLabCiCatalogResourceProjectComponentUsagesFilter(versionId, versionIds, componentName, sort);
    }
}
