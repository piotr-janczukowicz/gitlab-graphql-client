package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabPersonalAccessTokenCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String description;
    private LocalDate expiresAt;
    private Boolean sudo;
    private List<GitLabGranularScopeInput> granularScopes;

    private GitLabPersonalAccessTokenCreateInputBuilder() {}

    public static GitLabPersonalAccessTokenCreateInputBuilder builder() {
        return new GitLabPersonalAccessTokenCreateInputBuilder();
    }

    public static GitLabPersonalAccessTokenCreateInputBuilder builder(final GitLabPersonalAccessTokenCreateInput from) {
        return new GitLabPersonalAccessTokenCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .sudo(from.sudo())
                .granularScopes(from.granularScopes());
    }

    public GitLabPersonalAccessTokenCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPersonalAccessTokenCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPersonalAccessTokenCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPersonalAccessTokenCreateInputBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessTokenCreateInputBuilder sudo(final Boolean sudo) {
        this.sudo = sudo;
        return this;
    }

    public GitLabPersonalAccessTokenCreateInputBuilder granularScopes(final List<GitLabGranularScopeInput> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabPersonalAccessTokenCreateInput build() {
        return new GitLabPersonalAccessTokenCreateInput(clientMutationId, name, description, expiresAt, sudo, granularScopes);
    }
}
