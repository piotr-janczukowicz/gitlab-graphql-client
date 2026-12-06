package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentFlowConfigSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFoundationalChatAgentSelectorImpl implements GitLabAiFoundationalChatAgentSelector {

    private final Cursor cursor;

    GitLabAiFoundationalChatAgentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R flowConfig(
            final Function<GitLabAiFoundationalChatAgentFlowConfigSelector, R> selection) {
        return cursor.object(
                "flowConfig", child -> selection.apply(new GitLabAiFoundationalChatAgentFlowConfigSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabAiCatalogItemType itemType() {
        return cursor.requiredScalar(
                "itemType", LeafType.ofEnum(GitLabAiCatalogItemType::of, GitLabAiCatalogItemType.AGENT));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String reference() {
        return cursor.requiredScalar("reference", LeafType.STRING);
    }

    @Override
    public @Nullable String referenceWithVersion() {
        return cursor.scalar("referenceWithVersion", LeafType.STRING);
    }

    @Override
    public boolean selectableInChat() {
        return cursor.requiredScalar("selectableInChat", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String systemPrompt() {
        return cursor.scalar("systemPrompt", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> tools(final Function<GitLabAiCatalogBuiltInToolSelector, R> selection) {
        return cursor.requiredList(
                "tools", child -> selection.apply(new GitLabAiCatalogBuiltInToolSelectorImpl(child)));
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }

    @Override
    public GitLabAiCatalogItemVisibility visibility() {
        return cursor.requiredScalar(
                "visibility",
                LeafType.ofEnum(GitLabAiCatalogItemVisibility::of, GitLabAiCatalogItemVisibility.PRIVATE));
    }
}
