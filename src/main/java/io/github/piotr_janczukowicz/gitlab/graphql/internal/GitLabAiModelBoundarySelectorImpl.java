package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedFamilySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedProviderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryExcludedCountrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySummarySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelBoundarySelectorImpl implements GitLabAiModelBoundarySelector {

    private final Cursor cursor;

    GitLabAiModelBoundarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> blockedFamilies(
            final Function<GitLabAiModelBoundaryBlockedFamilySelector, R> selection) {
        return cursor.requiredList(
                "blockedFamilies", child -> selection.apply(new GitLabAiModelBoundaryBlockedFamilySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> blockedModels(
            final Function<GitLabAiModelBoundaryBlockedModelSelector, R> selection) {
        return cursor.requiredList(
                "blockedModels", child -> selection.apply(new GitLabAiModelBoundaryBlockedModelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> blockedProviders(
            final Function<GitLabAiModelBoundaryBlockedProviderSelector, R> selection) {
        return cursor.requiredList(
                "blockedProviders",
                child -> selection.apply(new GitLabAiModelBoundaryBlockedProviderSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> excludedDeveloperCountries(
            final Function<GitLabAiModelBoundaryExcludedCountrySelector, R> selection) {
        return cursor.requiredList(
                "excludedDeveloperCountries",
                child -> selection.apply(new GitLabAiModelBoundaryExcludedCountrySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> models(
            final Paging paging, final Function<GitLabAiModelBoundaryModelSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "models",
                child -> selection.apply(new GitLabAiModelBoundaryModelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int policyVersion() {
        return cursor.requiredScalar("policyVersion", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R summary(
            final Function<GitLabAiModelBoundarySummarySelector, R> selection) {
        return cursor.object("summary", child -> selection.apply(new GitLabAiModelBoundarySummarySelectorImpl(child)));
    }
}
