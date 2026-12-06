package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrganizationConfirmInputBuilder {

    private String clientMutationId;
    private String id;
    private List<String> groups;

    private GitLabOrganizationConfirmInputBuilder() {}

    public static GitLabOrganizationConfirmInputBuilder builder() {
        return new GitLabOrganizationConfirmInputBuilder();
    }

    public static GitLabOrganizationConfirmInputBuilder builder(final GitLabOrganizationConfirmInput from) {
        return new GitLabOrganizationConfirmInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .groups(from.groups());
    }

    public GitLabOrganizationConfirmInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationConfirmInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationConfirmInputBuilder groups(final List<String> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabOrganizationConfirmInput build() {
        return new GitLabOrganizationConfirmInput(clientMutationId, id, groups);
    }
}
