package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiFeatureSettingSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R allowList(Function<GitLabAiModelSelectionAllowListSelector, R> selection);

    List<String> compatibleLlms();

    <R extends @Nullable Object> @Nullable R defaultGitlabModel(
            Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    String feature();

    <R extends @Nullable Object> @Nullable R gitlabModel(
            Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    @Nullable String mainFeature();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pinnedGitlabModel(
            Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    String provider();

    @Nullable String releaseState();

    <R extends @Nullable Object> @Nullable R selfHostedModel(Function<GitLabAiSelfHostedModelSelector, R> selection);

    @Nullable String title();

    <R extends @Nullable Object> Connection<R> validGitlabModels(
            Paging paging, Function<GitLabAiModelSelectionOfferedModelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> validModels(
            Paging paging, Function<GitLabAiSelfHostedModelSelector, R> selection);
}
