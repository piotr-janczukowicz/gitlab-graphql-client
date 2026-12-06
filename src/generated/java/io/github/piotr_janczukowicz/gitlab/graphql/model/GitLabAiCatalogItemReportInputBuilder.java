package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemReportInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabAiCatalogItemReportReason reason;
    private String body;

    private GitLabAiCatalogItemReportInputBuilder() {}

    public static GitLabAiCatalogItemReportInputBuilder builder() {
        return new GitLabAiCatalogItemReportInputBuilder();
    }

    public static GitLabAiCatalogItemReportInputBuilder builder(final GitLabAiCatalogItemReportInput from) {
        return new GitLabAiCatalogItemReportInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .reason(from.reason())
                .body(from.body());
    }

    public GitLabAiCatalogItemReportInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemReportInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogItemReportInputBuilder reason(final GitLabAiCatalogItemReportReason reason) {
        this.reason = reason;
        return this;
    }

    public GitLabAiCatalogItemReportInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabAiCatalogItemReportInput build() {
        return new GitLabAiCatalogItemReportInput(clientMutationId, id, reason, body);
    }
}
