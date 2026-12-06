package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiModelSelectionNamespaceFeatureSettingSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R allowList(Function<GitLabAiModelSelectionAllowListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R defaultModel(
            Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    String feature();

    @Nullable String mainFeature();

    <R extends @Nullable Object> R namespace(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> List<R> selectableModels(
            Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R selectedModel(
            Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    @Nullable String title();
}
