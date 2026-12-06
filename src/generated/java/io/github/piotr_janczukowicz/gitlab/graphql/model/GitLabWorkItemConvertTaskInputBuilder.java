package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemConvertTaskInputBuilder {

    private Integer lineNumberEnd;
    private Integer lineNumberStart;
    private Integer lockVersion;
    private String title;
    private String workItemTypeId;

    private GitLabWorkItemConvertTaskInputBuilder() {}

    public static GitLabWorkItemConvertTaskInputBuilder builder() {
        return new GitLabWorkItemConvertTaskInputBuilder();
    }

    public static GitLabWorkItemConvertTaskInputBuilder builder(final GitLabWorkItemConvertTaskInput from) {
        return new GitLabWorkItemConvertTaskInputBuilder()
                .lineNumberEnd(from.lineNumberEnd())
                .lineNumberStart(from.lineNumberStart())
                .lockVersion(from.lockVersion())
                .title(from.title())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabWorkItemConvertTaskInputBuilder lineNumberEnd(final Integer lineNumberEnd) {
        this.lineNumberEnd = lineNumberEnd;
        return this;
    }

    public GitLabWorkItemConvertTaskInputBuilder lineNumberStart(final Integer lineNumberStart) {
        this.lineNumberStart = lineNumberStart;
        return this;
    }

    public GitLabWorkItemConvertTaskInputBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabWorkItemConvertTaskInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemConvertTaskInputBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabWorkItemConvertTaskInput build() {
        return new GitLabWorkItemConvertTaskInput(lineNumberEnd, lineNumberStart, lockVersion, title, workItemTypeId);
    }
}
