package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowToolCallApprovalMatchSelectorImpl
        implements GitLabDuoWorkflowToolCallApprovalMatchSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowToolCallApprovalMatchSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabDuoWorkflowToolCallApprovalMatchType matchType() {
        return cursor.scalar(
                "matchType",
                LeafType.ofEnum(
                        GitLabDuoWorkflowToolCallApprovalMatchType::of,
                        GitLabDuoWorkflowToolCallApprovalMatchType.EXACT_HASH));
    }

    @Override
    public boolean matched() {
        return cursor.requiredScalar("matched", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String matchedPattern() {
        return cursor.scalar("matchedPattern", LeafType.STRING);
    }
}
