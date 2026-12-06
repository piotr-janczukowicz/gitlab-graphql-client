package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityRefsUntrackInputBuilder {

    private String clientMutationId;
    private List<String> refIds;

    private GitLabSecurityRefsUntrackInputBuilder() {}

    public static GitLabSecurityRefsUntrackInputBuilder builder() {
        return new GitLabSecurityRefsUntrackInputBuilder();
    }

    public static GitLabSecurityRefsUntrackInputBuilder builder(final GitLabSecurityRefsUntrackInput from) {
        return new GitLabSecurityRefsUntrackInputBuilder()
                .clientMutationId(from.clientMutationId())
                .refIds(from.refIds());
    }

    public GitLabSecurityRefsUntrackInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityRefsUntrackInputBuilder refIds(final List<String> refIds) {
        this.refIds = refIds;
        return this;
    }

    public GitLabSecurityRefsUntrackInput build() {
        return new GitLabSecurityRefsUntrackInput(clientMutationId, refIds);
    }
}
