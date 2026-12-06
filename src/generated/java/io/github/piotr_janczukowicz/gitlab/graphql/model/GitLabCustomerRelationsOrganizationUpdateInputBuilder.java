package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomerRelationsOrganizationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private Double defaultRate;
    private String description;
    private Boolean active;

    private GitLabCustomerRelationsOrganizationUpdateInputBuilder() {}

    public static GitLabCustomerRelationsOrganizationUpdateInputBuilder builder() {
        return new GitLabCustomerRelationsOrganizationUpdateInputBuilder();
    }

    public static GitLabCustomerRelationsOrganizationUpdateInputBuilder builder(final GitLabCustomerRelationsOrganizationUpdateInput from) {
        return new GitLabCustomerRelationsOrganizationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .defaultRate(from.defaultRate())
                .description(from.description())
                .active(from.active());
    }

    public GitLabCustomerRelationsOrganizationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomerRelationsOrganizationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCustomerRelationsOrganizationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCustomerRelationsOrganizationUpdateInputBuilder defaultRate(final Double defaultRate) {
        this.defaultRate = defaultRate;
        return this;
    }

    public GitLabCustomerRelationsOrganizationUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCustomerRelationsOrganizationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCustomerRelationsOrganizationUpdateInput build() {
        return new GitLabCustomerRelationsOrganizationUpdateInput(clientMutationId, id, name, defaultRate, description, active);
    }
}
