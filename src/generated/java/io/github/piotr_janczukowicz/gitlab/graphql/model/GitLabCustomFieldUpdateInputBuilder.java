package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCustomFieldUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private List<GitLabCustomFieldSelectOptionInput> selectOptions;
    private List<String> workItemTypeIds;

    private GitLabCustomFieldUpdateInputBuilder() {}

    public static GitLabCustomFieldUpdateInputBuilder builder() {
        return new GitLabCustomFieldUpdateInputBuilder();
    }

    public static GitLabCustomFieldUpdateInputBuilder builder(final GitLabCustomFieldUpdateInput from) {
        return new GitLabCustomFieldUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .selectOptions(from.selectOptions())
                .workItemTypeIds(from.workItemTypeIds());
    }

    public GitLabCustomFieldUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomFieldUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCustomFieldUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCustomFieldUpdateInputBuilder selectOptions(final List<GitLabCustomFieldSelectOptionInput> selectOptions) {
        this.selectOptions = selectOptions;
        return this;
    }

    public GitLabCustomFieldUpdateInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabCustomFieldUpdateInput build() {
        return new GitLabCustomFieldUpdateInput(clientMutationId, id, name, selectOptions, workItemTypeIds);
    }
}
