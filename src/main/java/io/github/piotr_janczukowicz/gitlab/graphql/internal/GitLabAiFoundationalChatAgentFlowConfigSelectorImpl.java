package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentFlowConfigSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiFoundationalChatAgentFlowConfigSelectorImpl
        implements GitLabAiFoundationalChatAgentFlowConfigSelector {

    private final Cursor cursor;

    GitLabAiFoundationalChatAgentFlowConfigSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String flowConfigId() {
        return cursor.scalar("flowConfigId", LeafType.STRING);
    }

    @Override
    public @Nullable String flowConfigSchemaVersion() {
        return cursor.scalar("flowConfigSchemaVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String flowVersion() {
        return cursor.scalar("flowVersion", LeafType.STRING);
    }
}
