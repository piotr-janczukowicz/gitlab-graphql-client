package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTaskListToggleInputBuilder {

    private Boolean checked;
    private String lineSource;
    private String lineSourcepos;

    private GitLabTaskListToggleInputBuilder() {}

    public static GitLabTaskListToggleInputBuilder builder() {
        return new GitLabTaskListToggleInputBuilder();
    }

    public static GitLabTaskListToggleInputBuilder builder(final GitLabTaskListToggleInput from) {
        return new GitLabTaskListToggleInputBuilder()
                .checked(from.checked())
                .lineSource(from.lineSource())
                .lineSourcepos(from.lineSourcepos());
    }

    public GitLabTaskListToggleInputBuilder checked(final Boolean checked) {
        this.checked = checked;
        return this;
    }

    public GitLabTaskListToggleInputBuilder lineSource(final String lineSource) {
        this.lineSource = lineSource;
        return this;
    }

    public GitLabTaskListToggleInputBuilder lineSourcepos(final String lineSourcepos) {
        this.lineSourcepos = lineSourcepos;
        return this;
    }

    public GitLabTaskListToggleInput build() {
        return new GitLabTaskListToggleInput(checked, lineSource, lineSourcepos);
    }
}
