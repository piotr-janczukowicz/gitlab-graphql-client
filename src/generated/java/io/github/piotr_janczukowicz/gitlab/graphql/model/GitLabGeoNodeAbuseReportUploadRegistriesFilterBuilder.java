package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder builder(final GitLabGeoNodeAbuseReportUploadRegistriesFilter from) {
        return new GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeAbuseReportUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeAbuseReportUploadRegistriesFilter build() {
        return new GitLabGeoNodeAbuseReportUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
