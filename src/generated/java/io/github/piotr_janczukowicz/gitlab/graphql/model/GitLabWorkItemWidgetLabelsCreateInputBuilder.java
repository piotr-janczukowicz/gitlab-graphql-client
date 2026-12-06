package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetLabelsCreateInputBuilder {

    private List<String> labelIds;

    private GitLabWorkItemWidgetLabelsCreateInputBuilder() {}

    public static GitLabWorkItemWidgetLabelsCreateInputBuilder builder() {
        return new GitLabWorkItemWidgetLabelsCreateInputBuilder();
    }

    public static GitLabWorkItemWidgetLabelsCreateInputBuilder builder(final GitLabWorkItemWidgetLabelsCreateInput from) {
        return new GitLabWorkItemWidgetLabelsCreateInputBuilder()
                .labelIds(from.labelIds());
    }

    public GitLabWorkItemWidgetLabelsCreateInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabWorkItemWidgetLabelsCreateInput build() {
        return new GitLabWorkItemWidgetLabelsCreateInput(labelIds);
    }
}
