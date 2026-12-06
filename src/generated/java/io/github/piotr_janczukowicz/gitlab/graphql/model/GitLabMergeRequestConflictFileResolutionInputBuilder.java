package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestConflictFileResolutionInputBuilder {

    private String ourPath;
    private String theirPath;
    private List<GitLabMergeRequestConflictSectionResolutionInput> sections;
    private String content;

    private GitLabMergeRequestConflictFileResolutionInputBuilder() {}

    public static GitLabMergeRequestConflictFileResolutionInputBuilder builder() {
        return new GitLabMergeRequestConflictFileResolutionInputBuilder();
    }

    public static GitLabMergeRequestConflictFileResolutionInputBuilder builder(final GitLabMergeRequestConflictFileResolutionInput from) {
        return new GitLabMergeRequestConflictFileResolutionInputBuilder()
                .ourPath(from.ourPath())
                .theirPath(from.theirPath())
                .sections(from.sections())
                .content(from.content());
    }

    public GitLabMergeRequestConflictFileResolutionInputBuilder ourPath(final String ourPath) {
        this.ourPath = ourPath;
        return this;
    }

    public GitLabMergeRequestConflictFileResolutionInputBuilder theirPath(final String theirPath) {
        this.theirPath = theirPath;
        return this;
    }

    public GitLabMergeRequestConflictFileResolutionInputBuilder sections(final List<GitLabMergeRequestConflictSectionResolutionInput> sections) {
        this.sections = sections;
        return this;
    }

    public GitLabMergeRequestConflictFileResolutionInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabMergeRequestConflictFileResolutionInput build() {
        return new GitLabMergeRequestConflictFileResolutionInput(ourPath, theirPath, sections, content);
    }
}
