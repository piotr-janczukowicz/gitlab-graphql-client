package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMemberRoleAdminCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private List<GitLabMemberRoleAdminPermission> permissions;

    private GitLabMemberRoleAdminCreateInputBuilder() {}

    public static GitLabMemberRoleAdminCreateInputBuilder builder() {
        return new GitLabMemberRoleAdminCreateInputBuilder();
    }

    public static GitLabMemberRoleAdminCreateInputBuilder builder(final GitLabMemberRoleAdminCreateInput from) {
        return new GitLabMemberRoleAdminCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .permissions(from.permissions());
    }

    public GitLabMemberRoleAdminCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleAdminCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMemberRoleAdminCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMemberRoleAdminCreateInputBuilder permissions(final List<GitLabMemberRoleAdminPermission> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabMemberRoleAdminCreateInput build() {
        return new GitLabMemberRoleAdminCreateInput(clientMutationId, description, name, permissions);
    }
}
