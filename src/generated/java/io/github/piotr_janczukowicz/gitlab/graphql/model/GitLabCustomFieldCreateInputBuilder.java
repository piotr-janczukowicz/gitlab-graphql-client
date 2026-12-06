package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCustomFieldCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private GitLabCustomFieldType fieldType;
    private String name;
    private List<GitLabCustomFieldSelectOptionInput> selectOptions;
    private List<String> workItemTypeIds;

    private GitLabCustomFieldCreateInputBuilder() {}

    public static GitLabCustomFieldCreateInputBuilder builder() {
        return new GitLabCustomFieldCreateInputBuilder();
    }

    public static GitLabCustomFieldCreateInputBuilder builder(final GitLabCustomFieldCreateInput from) {
        return new GitLabCustomFieldCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .fieldType(from.fieldType())
                .name(from.name())
                .selectOptions(from.selectOptions())
                .workItemTypeIds(from.workItemTypeIds());
    }

    public GitLabCustomFieldCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomFieldCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabCustomFieldCreateInputBuilder fieldType(final GitLabCustomFieldType fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public GitLabCustomFieldCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCustomFieldCreateInputBuilder selectOptions(final List<GitLabCustomFieldSelectOptionInput> selectOptions) {
        this.selectOptions = selectOptions;
        return this;
    }

    public GitLabCustomFieldCreateInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabCustomFieldCreateInput build() {
        return new GitLabCustomFieldCreateInput(clientMutationId, groupPath, fieldType, name, selectOptions, workItemTypeIds);
    }
}
