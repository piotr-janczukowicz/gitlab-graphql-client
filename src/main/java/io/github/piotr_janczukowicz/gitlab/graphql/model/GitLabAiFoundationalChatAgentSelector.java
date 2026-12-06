package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiFoundationalChatAgentSelector {

    @Nullable String avatarUrl();

    String description();

    <R extends @Nullable Object> @Nullable R flowConfig(
            Function<GitLabAiFoundationalChatAgentFlowConfigSelector, R> selection);

    String id();

    GitLabAiCatalogItemType itemType();

    String name();

    String reference();

    @Nullable String referenceWithVersion();

    boolean selectableInChat();

    @Nullable String systemPrompt();

    <R extends @Nullable Object> List<R> tools(Function<GitLabAiCatalogBuiltInToolSelector, R> selection);

    @Nullable String version();

    GitLabAiCatalogItemVisibility visibility();
}
