package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMemberRoleUpdateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private List<GitLabMemberRolePermission> permissions;
    private String id;

    private GitLabMemberRoleUpdateInputBuilder() {}

    public static GitLabMemberRoleUpdateInputBuilder builder() {
        return new GitLabMemberRoleUpdateInputBuilder();
    }

    public static GitLabMemberRoleUpdateInputBuilder builder(final GitLabMemberRoleUpdateInput from) {
        return new GitLabMemberRoleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .permissions(from.permissions())
                .id(from.id());
    }

    public GitLabMemberRoleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMemberRoleUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMemberRoleUpdateInputBuilder permissions(final List<GitLabMemberRolePermission> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabMemberRoleUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMemberRoleUpdateInput build() {
        return new GitLabMemberRoleUpdateInput(clientMutationId, description, name, permissions, id);
    }
}
