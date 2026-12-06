package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder builder(final GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter from) {
        return new GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter build() {
        return new GitLabGeoNodeAlertManagementMetricImageUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
