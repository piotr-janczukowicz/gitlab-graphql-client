package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicTreeNodeFieldsInputTypeBuilder {

    private String id;
    private String adjacentReferenceId;
    private GitLabMoveType relativePosition;
    private String newParentId;

    private GitLabEpicTreeNodeFieldsInputTypeBuilder() {}

    public static GitLabEpicTreeNodeFieldsInputTypeBuilder builder() {
        return new GitLabEpicTreeNodeFieldsInputTypeBuilder();
    }

    public static GitLabEpicTreeNodeFieldsInputTypeBuilder builder(final GitLabEpicTreeNodeFieldsInputType from) {
        return new GitLabEpicTreeNodeFieldsInputTypeBuilder()
                .id(from.id())
                .adjacentReferenceId(from.adjacentReferenceId())
                .relativePosition(from.relativePosition())
                .newParentId(from.newParentId());
    }

    public GitLabEpicTreeNodeFieldsInputTypeBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEpicTreeNodeFieldsInputTypeBuilder adjacentReferenceId(final String adjacentReferenceId) {
        this.adjacentReferenceId = adjacentReferenceId;
        return this;
    }

    public GitLabEpicTreeNodeFieldsInputTypeBuilder relativePosition(final GitLabMoveType relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabEpicTreeNodeFieldsInputTypeBuilder newParentId(final String newParentId) {
        this.newParentId = newParentId;
        return this;
    }

    public GitLabEpicTreeNodeFieldsInputType build() {
        return new GitLabEpicTreeNodeFieldsInputType(id, adjacentReferenceId, relativePosition, newParentId);
    }
}
