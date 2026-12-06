package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEpicBoardCreateInputBuilder {

    private String clientMutationId;
    private Boolean displayColors;
    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private List<String> labels;
    private List<String> labelIds;
    private String groupPath;

    private GitLabEpicBoardCreateInputBuilder() {}

    public static GitLabEpicBoardCreateInputBuilder builder() {
        return new GitLabEpicBoardCreateInputBuilder();
    }

    public static GitLabEpicBoardCreateInputBuilder builder(final GitLabEpicBoardCreateInput from) {
        return new GitLabEpicBoardCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .displayColors(from.displayColors())
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .labels(from.labels())
                .labelIds(from.labelIds())
                .groupPath(from.groupPath());
    }

    public GitLabEpicBoardCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder displayColors(final Boolean displayColors) {
        this.displayColors = displayColors;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabEpicBoardCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabEpicBoardCreateInput build() {
        return new GitLabEpicBoardCreateInput(clientMutationId, displayColors, name, hideBacklogList, hideClosedList, labels, labelIds, groupPath);
    }
}
