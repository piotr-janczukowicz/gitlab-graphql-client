package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabJiraUserSelectorImpl implements GitLabJiraUserSelector {

    private final Cursor cursor;

    GitLabJiraUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer gitlabId() {
        return cursor.scalar("gitlabId", LeafType.INT);
    }

    @Override
    public @Nullable String gitlabName() {
        return cursor.scalar("gitlabName", LeafType.STRING);
    }

    @Override
    public @Nullable String gitlabUsername() {
        return cursor.scalar("gitlabUsername", LeafType.STRING);
    }

    @Override
    public String jiraAccountId() {
        return cursor.requiredScalar("jiraAccountId", LeafType.STRING);
    }

    @Override
    public String jiraDisplayName() {
        return cursor.requiredScalar("jiraDisplayName", LeafType.STRING);
    }

    @Override
    public @Nullable String jiraEmail() {
        return cursor.scalar("jiraEmail", LeafType.STRING);
    }
}
