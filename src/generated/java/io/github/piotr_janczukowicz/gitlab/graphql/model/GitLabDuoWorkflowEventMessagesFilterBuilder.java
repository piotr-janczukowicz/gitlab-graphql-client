package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoWorkflowEventMessagesFilterBuilder {

    private Boolean includePendingRequests;
    private List<GitLabDuoMessageKind> kinds;
    private String search;

    private GitLabDuoWorkflowEventMessagesFilterBuilder() {}

    public static GitLabDuoWorkflowEventMessagesFilterBuilder builder() {
        return new GitLabDuoWorkflowEventMessagesFilterBuilder();
    }

    public static GitLabDuoWorkflowEventMessagesFilterBuilder builder(final GitLabDuoWorkflowEventMessagesFilter from) {
        return new GitLabDuoWorkflowEventMessagesFilterBuilder()
                .includePendingRequests(from.includePendingRequests())
                .kinds(from.kinds())
                .search(from.search());
    }

    public GitLabDuoWorkflowEventMessagesFilterBuilder includePendingRequests(final Boolean includePendingRequests) {
        this.includePendingRequests = includePendingRequests;
        return this;
    }

    public GitLabDuoWorkflowEventMessagesFilterBuilder kinds(final List<GitLabDuoMessageKind> kinds) {
        this.kinds = kinds;
        return this;
    }

    public GitLabDuoWorkflowEventMessagesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabDuoWorkflowEventMessagesFilter build() {
        return new GitLabDuoWorkflowEventMessagesFilter(includePendingRequests, kinds, search);
    }
}
