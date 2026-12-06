package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder builder(final GitLabGeoNodePersonalSnippetUploadRegistriesFilter from) {
        return new GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodePersonalSnippetUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodePersonalSnippetUploadRegistriesFilter build() {
        return new GitLabGeoNodePersonalSnippetUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
