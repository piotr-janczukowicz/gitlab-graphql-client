package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogAgentVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogAgentVersionSelectorImpl implements GitLabAiCatalogAgentVersionSelector {

    private final Cursor cursor;

    GitLabAiCatalogAgentVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public boolean deprecated() {
        return cursor.requiredScalar("deprecated", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String humanVersionName() {
        return cursor.scalar("humanVersionName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R item(final Function<GitLabAiCatalogItemSelector, R> selection) {
        return cursor.requiredObject("item", child -> selection.apply(new GitLabAiCatalogItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mcpServers(
            final Paging paging, final Function<GitLabAiCatalogMcpServerSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "mcpServers",
                child -> selection.apply(new GitLabAiCatalogMcpServerSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public List<String> mcpTools() {
        return cursor.scalarList("mcpTools", LeafType.STRING);
    }

    @Override
    public boolean released() {
        return cursor.requiredScalar("released", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant releasedAt() {
        return cursor.scalar("releasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String systemPrompt() {
        return cursor.scalar("systemPrompt", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tools(
            final Paging paging, final Function<GitLabAiCatalogBuiltInToolSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "tools",
                child -> selection.apply(new GitLabAiCatalogBuiltInToolSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String userPrompt() {
        return cursor.scalar("userPrompt", LeafType.STRING);
    }

    @Override
    public @Nullable String versionName() {
        return cursor.scalar("versionName", LeafType.STRING);
    }
}
