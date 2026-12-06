package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetDevelopmentCreateInputBuilder {

    private GitLabMergeRequestWorkItemLinkType linkType;
    private List<String> mergeRequestIds;

    private GitLabWorkItemWidgetDevelopmentCreateInputBuilder() {}

    public static GitLabWorkItemWidgetDevelopmentCreateInputBuilder builder() {
        return new GitLabWorkItemWidgetDevelopmentCreateInputBuilder();
    }

    public static GitLabWorkItemWidgetDevelopmentCreateInputBuilder builder(final GitLabWorkItemWidgetDevelopmentCreateInput from) {
        return new GitLabWorkItemWidgetDevelopmentCreateInputBuilder()
                .linkType(from.linkType())
                .mergeRequestIds(from.mergeRequestIds());
    }

    public GitLabWorkItemWidgetDevelopmentCreateInputBuilder linkType(final GitLabMergeRequestWorkItemLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabWorkItemWidgetDevelopmentCreateInputBuilder mergeRequestIds(final List<String> mergeRequestIds) {
        this.mergeRequestIds = mergeRequestIds;
        return this;
    }

    public GitLabWorkItemWidgetDevelopmentCreateInput build() {
        return new GitLabWorkItemWidgetDevelopmentCreateInput(linkType, mergeRequestIds);
    }
}
