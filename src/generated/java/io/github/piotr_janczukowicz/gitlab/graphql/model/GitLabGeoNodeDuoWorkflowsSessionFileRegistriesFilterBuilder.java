package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder builder(final GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter from) {
        return new GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter build() {
        return new GitLabGeoNodeDuoWorkflowsSessionFileRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
