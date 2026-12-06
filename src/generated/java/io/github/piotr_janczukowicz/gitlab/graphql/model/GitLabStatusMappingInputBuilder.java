package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabStatusMappingInputBuilder {

    private String oldStatusId;
    private String newStatusId;

    private GitLabStatusMappingInputBuilder() {}

    public static GitLabStatusMappingInputBuilder builder() {
        return new GitLabStatusMappingInputBuilder();
    }

    public static GitLabStatusMappingInputBuilder builder(final GitLabStatusMappingInput from) {
        return new GitLabStatusMappingInputBuilder()
                .oldStatusId(from.oldStatusId())
                .newStatusId(from.newStatusId());
    }

    public GitLabStatusMappingInputBuilder oldStatusId(final String oldStatusId) {
        this.oldStatusId = oldStatusId;
        return this;
    }

    public GitLabStatusMappingInputBuilder newStatusId(final String newStatusId) {
        this.newStatusId = newStatusId;
        return this;
    }

    public GitLabStatusMappingInput build() {
        return new GitLabStatusMappingInput(oldStatusId, newStatusId);
    }
}
