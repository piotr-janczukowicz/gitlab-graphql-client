package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomerRelationsOrganizationCreateInputBuilder {

    private String clientMutationId;
    private String groupId;
    private String name;
    private Double defaultRate;
    private String description;

    private GitLabCustomerRelationsOrganizationCreateInputBuilder() {}

    public static GitLabCustomerRelationsOrganizationCreateInputBuilder builder() {
        return new GitLabCustomerRelationsOrganizationCreateInputBuilder();
    }

    public static GitLabCustomerRelationsOrganizationCreateInputBuilder builder(final GitLabCustomerRelationsOrganizationCreateInput from) {
        return new GitLabCustomerRelationsOrganizationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId())
                .name(from.name())
                .defaultRate(from.defaultRate())
                .description(from.description());
    }

    public GitLabCustomerRelationsOrganizationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomerRelationsOrganizationCreateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabCustomerRelationsOrganizationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCustomerRelationsOrganizationCreateInputBuilder defaultRate(final Double defaultRate) {
        this.defaultRate = defaultRate;
        return this;
    }

    public GitLabCustomerRelationsOrganizationCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCustomerRelationsOrganizationCreateInput build() {
        return new GitLabCustomerRelationsOrganizationCreateInput(clientMutationId, groupId, name, defaultRate, description);
    }
}
