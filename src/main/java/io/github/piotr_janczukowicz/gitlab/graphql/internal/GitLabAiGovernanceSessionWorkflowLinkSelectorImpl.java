package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceLinkedSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionWorkflowLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceSessionWorkflowLinkSelectorImpl implements GitLabAiGovernanceSessionWorkflowLinkSelector {

    private final Cursor cursor;

    GitLabAiGovernanceSessionWorkflowLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabDuoWorkflowWorkflowLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(GitLabDuoWorkflowWorkflowLinkType::of, GitLabDuoWorkflowWorkflowLinkType.SOURCE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R linkedSession(
            final Function<GitLabAiGovernanceLinkedSessionSelector, R> selection) {
        return cursor.object(
                "linkedSession", child -> selection.apply(new GitLabAiGovernanceLinkedSessionSelectorImpl(child)));
    }
}
