package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDestroyPackagesInputBuilder {

    private String clientMutationId;
    private List<String> ids;

    private GitLabDestroyPackagesInputBuilder() {}

    public static GitLabDestroyPackagesInputBuilder builder() {
        return new GitLabDestroyPackagesInputBuilder();
    }

    public static GitLabDestroyPackagesInputBuilder builder(final GitLabDestroyPackagesInput from) {
        return new GitLabDestroyPackagesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids());
    }

    public GitLabDestroyPackagesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyPackagesInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabDestroyPackagesInput build() {
        return new GitLabDestroyPackagesInput(clientMutationId, ids);
    }
}
