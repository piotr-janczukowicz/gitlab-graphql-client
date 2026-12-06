package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelProvider;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelReleaseState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiSelfHostedModelSelectorImpl implements GitLabAiSelfHostedModelSelector {

    private final Cursor cursor;

    GitLabAiSelfHostedModelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String apiToken() {
        return cursor.scalar("apiToken", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String endpoint() {
        return cursor.scalar("endpoint", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> featureSettings(
            final Paging paging, final Function<GitLabAiFeatureSettingSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "featureSettings",
                child -> selection.apply(new GitLabAiFeatureSettingSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public boolean hasApiToken() {
        return cursor.requiredScalar("hasApiToken", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String iamRole() {
        return cursor.scalar("iamRole", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String identifier() {
        return cursor.scalar("identifier", LeafType.STRING);
    }

    @Override
    public String model() {
        return cursor.requiredScalar("model", LeafType.STRING);
    }

    @Override
    public String modelDisplayName() {
        return cursor.requiredScalar("modelDisplayName", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabAiSelfHostedModelProvider provider() {
        return cursor.requiredScalar(
                "provider", LeafType.ofEnum(GitLabAiSelfHostedModelProvider::of, GitLabAiSelfHostedModelProvider.API));
    }

    @Override
    public GitLabAiSelfHostedModelReleaseState releaseState() {
        return cursor.requiredScalar(
                "releaseState",
                LeafType.ofEnum(
                        GitLabAiSelfHostedModelReleaseState::of, GitLabAiSelfHostedModelReleaseState.EXPERIMENTAL));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
