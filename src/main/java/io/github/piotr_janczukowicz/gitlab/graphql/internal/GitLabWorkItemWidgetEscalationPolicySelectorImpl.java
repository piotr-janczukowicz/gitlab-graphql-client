package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetEscalationPolicySelectorImpl implements GitLabWorkItemWidgetEscalationPolicySelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetEscalationPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R escalationPolicy(
            final Function<GitLabEscalationPolicyTypeSelector, R> selection) {
        return cursor.object(
                "escalationPolicy", child -> selection.apply(new GitLabEscalationPolicyTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
