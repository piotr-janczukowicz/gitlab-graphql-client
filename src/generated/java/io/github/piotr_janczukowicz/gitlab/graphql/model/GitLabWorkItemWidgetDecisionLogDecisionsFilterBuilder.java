package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder {

    private List<GitLabWorkItemDecisionState> states;

    private GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder() {}

    public static GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder builder() {
        return new GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder();
    }

    public static GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder builder(final GitLabWorkItemWidgetDecisionLogDecisionsFilter from) {
        return new GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder()
                .states(from.states());
    }

    public GitLabWorkItemWidgetDecisionLogDecisionsFilterBuilder states(final List<GitLabWorkItemDecisionState> states) {
        this.states = states;
        return this;
    }

    public GitLabWorkItemWidgetDecisionLogDecisionsFilter build() {
        return new GitLabWorkItemWidgetDecisionLogDecisionsFilter(states);
    }
}
