package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder builder(final GitLabGeoNodeProjectTopicUploadRegistriesFilter from) {
        return new GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeProjectTopicUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeProjectTopicUploadRegistriesFilter build() {
        return new GitLabGeoNodeProjectTopicUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
