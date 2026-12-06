package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeLfsObjectRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeLfsObjectRegistriesFilterBuilder() {}

    public static GitLabGeoNodeLfsObjectRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeLfsObjectRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeLfsObjectRegistriesFilterBuilder builder(final GitLabGeoNodeLfsObjectRegistriesFilter from) {
        return new GitLabGeoNodeLfsObjectRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeLfsObjectRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeLfsObjectRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeLfsObjectRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeLfsObjectRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeLfsObjectRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeLfsObjectRegistriesFilter build() {
        return new GitLabGeoNodeLfsObjectRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
