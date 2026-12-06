package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFirstPartyToolPermissionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDuoWorkflowFirstPartyToolPermissionSelectorImpl
        implements GitLabDuoWorkflowFirstPartyToolPermissionSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowFirstPartyToolPermissionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabAiToolPermission permission() {
        return cursor.requiredScalar(
                "permission", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }
}
