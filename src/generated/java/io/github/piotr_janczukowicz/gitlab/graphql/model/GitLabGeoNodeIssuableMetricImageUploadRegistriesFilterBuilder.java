package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder builder(final GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter from) {
        return new GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeIssuableMetricImageUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter build() {
        return new GitLabGeoNodeIssuableMetricImageUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
