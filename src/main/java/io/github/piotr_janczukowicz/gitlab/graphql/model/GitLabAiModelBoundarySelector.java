package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiModelBoundarySelector {

    <R extends @Nullable Object> List<R> blockedFamilies(
            Function<GitLabAiModelBoundaryBlockedFamilySelector, R> selection);

    <R extends @Nullable Object> List<R> blockedModels(
            Function<GitLabAiModelBoundaryBlockedModelSelector, R> selection);

    <R extends @Nullable Object> List<R> blockedProviders(
            Function<GitLabAiModelBoundaryBlockedProviderSelector, R> selection);

    <R extends @Nullable Object> List<R> excludedDeveloperCountries(
            Function<GitLabAiModelBoundaryExcludedCountrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> models(
            Paging paging, Function<GitLabAiModelBoundaryModelSelector, R> selection);

    int policyVersion();

    <R extends @Nullable Object> @Nullable R summary(Function<GitLabAiModelBoundarySummarySelector, R> selection);
}
