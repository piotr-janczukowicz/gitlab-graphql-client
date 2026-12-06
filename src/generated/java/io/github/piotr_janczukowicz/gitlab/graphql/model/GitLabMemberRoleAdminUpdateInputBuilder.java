package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMemberRoleAdminUpdateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private List<GitLabMemberRoleAdminPermission> permissions;
    private String id;

    private GitLabMemberRoleAdminUpdateInputBuilder() {}

    public static GitLabMemberRoleAdminUpdateInputBuilder builder() {
        return new GitLabMemberRoleAdminUpdateInputBuilder();
    }

    public static GitLabMemberRoleAdminUpdateInputBuilder builder(final GitLabMemberRoleAdminUpdateInput from) {
        return new GitLabMemberRoleAdminUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .permissions(from.permissions())
                .id(from.id());
    }

    public GitLabMemberRoleAdminUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleAdminUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMemberRoleAdminUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMemberRoleAdminUpdateInputBuilder permissions(final List<GitLabMemberRoleAdminPermission> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabMemberRoleAdminUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMemberRoleAdminUpdateInput build() {
        return new GitLabMemberRoleAdminUpdateInput(clientMutationId, description, name, permissions, id);
    }
}
