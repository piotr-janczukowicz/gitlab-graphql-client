package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomerRelationsContactCreateInputBuilder {

    private String clientMutationId;
    private String groupId;
    private String organizationId;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String description;

    private GitLabCustomerRelationsContactCreateInputBuilder() {}

    public static GitLabCustomerRelationsContactCreateInputBuilder builder() {
        return new GitLabCustomerRelationsContactCreateInputBuilder();
    }

    public static GitLabCustomerRelationsContactCreateInputBuilder builder(final GitLabCustomerRelationsContactCreateInput from) {
        return new GitLabCustomerRelationsContactCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId())
                .organizationId(from.organizationId())
                .firstName(from.firstName())
                .lastName(from.lastName())
                .phone(from.phone())
                .email(from.email())
                .description(from.description());
    }

    public GitLabCustomerRelationsContactCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder firstName(final String firstName) {
        this.firstName = firstName;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder lastName(final String lastName) {
        this.lastName = lastName;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder phone(final String phone) {
        this.phone = phone;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCustomerRelationsContactCreateInput build() {
        return new GitLabCustomerRelationsContactCreateInput(clientMutationId, groupId, organizationId, firstName, lastName, phone, email, description);
    }
}
