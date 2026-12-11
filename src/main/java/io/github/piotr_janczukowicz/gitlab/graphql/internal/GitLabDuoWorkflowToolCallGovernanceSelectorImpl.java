package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallGovernanceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowToolCallGovernanceSelectorImpl implements GitLabDuoWorkflowToolCallGovernanceSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowToolCallGovernanceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String governingContainerPath() {
        return cursor.scalar("governingContainerPath", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public GitLabAiToolPermission permission() {
        return cursor.requiredScalar(
                "permission", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }
}
