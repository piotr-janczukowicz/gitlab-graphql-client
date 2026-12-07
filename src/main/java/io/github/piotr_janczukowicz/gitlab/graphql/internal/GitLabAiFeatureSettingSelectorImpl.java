package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFeatureSettingSelectorImpl implements GitLabAiFeatureSettingSelector {

    private final Cursor cursor;

    GitLabAiFeatureSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R allowList(
            final Function<GitLabAiModelSelectionAllowListSelector, R> selection) {
        return cursor.object(
                "allowList", child -> selection.apply(new GitLabAiModelSelectionAllowListSelectorImpl(child)));
    }

    @Override
    public List<String> compatibleLlms() {
        return cursor.scalarList("compatibleLlms", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultGitlabModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "defaultGitlabModel",
                child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public String feature() {
        return cursor.requiredScalar("feature", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R gitlabModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "gitlabModel", child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public @Nullable String mainFeature() {
        return cursor.scalar("mainFeature", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pinnedGitlabModel(
            final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        return cursor.object(
                "pinnedGitlabModel",
                child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)));
    }

    @Override
    public String provider() {
        return cursor.requiredScalar("provider", LeafType.STRING);
    }

    @Override
    public @Nullable String releaseState() {
        return cursor.scalar("releaseState", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R selfHostedModel(
            final Function<GitLabAiSelfHostedModelSelector, R> selection) {
        return cursor.object(
                "selfHostedModel", child -> selection.apply(new GitLabAiSelfHostedModelSelectorImpl(child)));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> validGitlabModels(
            final Paging paging, final Function<GitLabAiModelSelectionOfferedModelSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "validGitlabModels",
                child -> selection.apply(new GitLabAiModelSelectionOfferedModelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> validModels(
            final Paging paging, final Function<GitLabAiSelfHostedModelSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "validModels",
                child -> selection.apply(new GitLabAiSelfHostedModelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
