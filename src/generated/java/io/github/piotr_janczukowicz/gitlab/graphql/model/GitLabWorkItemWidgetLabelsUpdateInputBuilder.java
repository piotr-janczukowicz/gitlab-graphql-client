package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetLabelsUpdateInputBuilder {

    private List<String> addLabelIds;
    private List<String> removeLabelIds;

    private GitLabWorkItemWidgetLabelsUpdateInputBuilder() {}

    public static GitLabWorkItemWidgetLabelsUpdateInputBuilder builder() {
        return new GitLabWorkItemWidgetLabelsUpdateInputBuilder();
    }

    public static GitLabWorkItemWidgetLabelsUpdateInputBuilder builder(final GitLabWorkItemWidgetLabelsUpdateInput from) {
        return new GitLabWorkItemWidgetLabelsUpdateInputBuilder()
                .addLabelIds(from.addLabelIds())
                .removeLabelIds(from.removeLabelIds());
    }

    public GitLabWorkItemWidgetLabelsUpdateInputBuilder addLabelIds(final List<String> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabWorkItemWidgetLabelsUpdateInputBuilder removeLabelIds(final List<String> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabWorkItemWidgetLabelsUpdateInput build() {
        return new GitLabWorkItemWidgetLabelsUpdateInput(addLabelIds, removeLabelIds);
    }
}
