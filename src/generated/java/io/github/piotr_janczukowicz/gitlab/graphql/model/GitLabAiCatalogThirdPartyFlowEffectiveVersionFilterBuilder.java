package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder {

    private String projectId;
    private String groupId;

    private GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder() {}

    public static GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder builder() {
        return new GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder();
    }

    public static GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder builder(final GitLabAiCatalogThirdPartyFlowEffectiveVersionFilter from) {
        return new GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder()
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowEffectiveVersionFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowEffectiveVersionFilter build() {
        return new GitLabAiCatalogThirdPartyFlowEffectiveVersionFilter(projectId, groupId);
    }
}
