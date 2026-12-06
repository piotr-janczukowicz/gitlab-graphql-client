package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeAchievementUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeAchievementUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeAchievementUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeAchievementUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeAchievementUploadRegistriesFilterBuilder builder(final GitLabGeoNodeAchievementUploadRegistriesFilter from) {
        return new GitLabGeoNodeAchievementUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeAchievementUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeAchievementUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeAchievementUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeAchievementUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeAchievementUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeAchievementUploadRegistriesFilter build() {
        return new GitLabGeoNodeAchievementUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
