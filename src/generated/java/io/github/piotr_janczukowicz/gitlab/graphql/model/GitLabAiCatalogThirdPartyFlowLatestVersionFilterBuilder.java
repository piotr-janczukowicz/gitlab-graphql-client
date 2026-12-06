package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder {

    private Boolean released;

    private GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder() {}

    public static GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder builder() {
        return new GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder();
    }

    public static GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder builder(final GitLabAiCatalogThirdPartyFlowLatestVersionFilter from) {
        return new GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder()
                .released(from.released());
    }

    public GitLabAiCatalogThirdPartyFlowLatestVersionFilterBuilder released(final Boolean released) {
        this.released = released;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowLatestVersionFilter build() {
        return new GitLabAiCatalogThirdPartyFlowLatestVersionFilter(released);
    }
}
