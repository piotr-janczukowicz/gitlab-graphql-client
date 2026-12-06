package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEpicBoardUpdateInputBuilder {

    private String clientMutationId;
    private Boolean displayColors;
    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private List<String> labels;
    private List<String> labelIds;
    private String id;

    private GitLabEpicBoardUpdateInputBuilder() {}

    public static GitLabEpicBoardUpdateInputBuilder builder() {
        return new GitLabEpicBoardUpdateInputBuilder();
    }

    public static GitLabEpicBoardUpdateInputBuilder builder(final GitLabEpicBoardUpdateInput from) {
        return new GitLabEpicBoardUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .displayColors(from.displayColors())
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .labels(from.labels())
                .labelIds(from.labelIds())
                .id(from.id());
    }

    public GitLabEpicBoardUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder displayColors(final Boolean displayColors) {
        this.displayColors = displayColors;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabEpicBoardUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBoardUpdateInput build() {
        return new GitLabEpicBoardUpdateInput(clientMutationId, displayColors, name, hideBacklogList, hideClosedList, labels, labelIds, id);
    }
}
