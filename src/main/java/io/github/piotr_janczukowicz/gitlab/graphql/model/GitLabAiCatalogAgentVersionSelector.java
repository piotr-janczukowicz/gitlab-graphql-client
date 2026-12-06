package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogAgentVersionSelector {

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    boolean deprecated();

    @Nullable String humanVersionName();

    String id();

    <R extends @Nullable Object> R item(Function<GitLabAiCatalogItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> mcpServers(
            Paging paging, Function<GitLabAiCatalogMcpServerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> mcpTools();

    boolean released();

    @Nullable Instant releasedAt();

    @Nullable String systemPrompt();

    <R extends @Nullable Object> Connection<R> tools(
            Paging paging, Function<GitLabAiCatalogBuiltInToolSelector, R> selection);

    Instant updatedAt();

    @Nullable String userPrompt();

    @Nullable String versionName();
}
