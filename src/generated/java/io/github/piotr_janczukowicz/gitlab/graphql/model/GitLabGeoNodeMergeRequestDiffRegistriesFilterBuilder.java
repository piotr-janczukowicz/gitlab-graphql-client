package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder() {}

    public static GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder builder(final GitLabGeoNodeMergeRequestDiffRegistriesFilter from) {
        return new GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeMergeRequestDiffRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeMergeRequestDiffRegistriesFilter build() {
        return new GitLabGeoNodeMergeRequestDiffRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
