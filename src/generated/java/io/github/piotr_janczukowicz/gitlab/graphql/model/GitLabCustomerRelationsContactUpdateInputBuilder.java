package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomerRelationsContactUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String organizationId;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String description;
    private Boolean active;

    private GitLabCustomerRelationsContactUpdateInputBuilder() {}

    public static GitLabCustomerRelationsContactUpdateInputBuilder builder() {
        return new GitLabCustomerRelationsContactUpdateInputBuilder();
    }

    public static GitLabCustomerRelationsContactUpdateInputBuilder builder(final GitLabCustomerRelationsContactUpdateInput from) {
        return new GitLabCustomerRelationsContactUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .organizationId(from.organizationId())
                .firstName(from.firstName())
                .lastName(from.lastName())
                .phone(from.phone())
                .email(from.email())
                .description(from.description())
                .active(from.active());
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder firstName(final String firstName) {
        this.firstName = firstName;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder lastName(final String lastName) {
        this.lastName = lastName;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder phone(final String phone) {
        this.phone = phone;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCustomerRelationsContactUpdateInput build() {
        return new GitLabCustomerRelationsContactUpdateInput(clientMutationId, id, organizationId, firstName, lastName, phone, email, description, active);
    }
}
