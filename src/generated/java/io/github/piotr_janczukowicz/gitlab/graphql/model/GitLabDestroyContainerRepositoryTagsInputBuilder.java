package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDestroyContainerRepositoryTagsInputBuilder {

    private String clientMutationId;
    private String id;
    private List<String> tagNames;

    private GitLabDestroyContainerRepositoryTagsInputBuilder() {}

    public static GitLabDestroyContainerRepositoryTagsInputBuilder builder() {
        return new GitLabDestroyContainerRepositoryTagsInputBuilder();
    }

    public static GitLabDestroyContainerRepositoryTagsInputBuilder builder(final GitLabDestroyContainerRepositoryTagsInput from) {
        return new GitLabDestroyContainerRepositoryTagsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .tagNames(from.tagNames());
    }

    public GitLabDestroyContainerRepositoryTagsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyContainerRepositoryTagsInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyContainerRepositoryTagsInputBuilder tagNames(final List<String> tagNames) {
        this.tagNames = tagNames;
        return this;
    }

    public GitLabDestroyContainerRepositoryTagsInput build() {
        return new GitLabDestroyContainerRepositoryTagsInput(clientMutationId, id, tagNames);
    }
}
