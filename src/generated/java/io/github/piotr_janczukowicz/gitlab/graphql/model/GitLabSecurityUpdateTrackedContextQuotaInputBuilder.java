package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityUpdateTrackedContextQuotaInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private Integer quota;

    private GitLabSecurityUpdateTrackedContextQuotaInputBuilder() {}

    public static GitLabSecurityUpdateTrackedContextQuotaInputBuilder builder() {
        return new GitLabSecurityUpdateTrackedContextQuotaInputBuilder();
    }

    public static GitLabSecurityUpdateTrackedContextQuotaInputBuilder builder(final GitLabSecurityUpdateTrackedContextQuotaInput from) {
        return new GitLabSecurityUpdateTrackedContextQuotaInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .quota(from.quota());
    }

    public GitLabSecurityUpdateTrackedContextQuotaInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityUpdateTrackedContextQuotaInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSecurityUpdateTrackedContextQuotaInputBuilder quota(final Integer quota) {
        this.quota = quota;
        return this;
    }

    public GitLabSecurityUpdateTrackedContextQuotaInput build() {
        return new GitLabSecurityUpdateTrackedContextQuotaInput(clientMutationId, organizationId, quota);
    }
}
