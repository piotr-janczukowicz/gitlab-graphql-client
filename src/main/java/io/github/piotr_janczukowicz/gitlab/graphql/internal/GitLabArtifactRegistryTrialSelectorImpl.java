package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialCreditsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialNotEligibleReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialOfferSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryTrialSelectorImpl implements GitLabArtifactRegistryTrialSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryTrialSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R credits(
            final Function<GitLabArtifactRegistryTrialCreditsSelector, R> selection) {
        return cursor.object(
                "credits", child -> selection.apply(new GitLabArtifactRegistryTrialCreditsSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate expiresOn() {
        return cursor.scalar("expiresOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable GitLabArtifactRegistryTrialNotEligibleReason notEligibleReason() {
        return cursor.scalar(
                "notEligibleReason",
                LeafType.ofEnum(
                        GitLabArtifactRegistryTrialNotEligibleReason::of,
                        GitLabArtifactRegistryTrialNotEligibleReason.NO_TOP_LEVEL_GROUP));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R offer(
            final Function<GitLabArtifactRegistryTrialOfferSelector, R> selection) {
        return cursor.object(
                "offer", child -> selection.apply(new GitLabArtifactRegistryTrialOfferSelectorImpl(child)));
    }

    @Override
    public GitLabArtifactRegistryTrialState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(GitLabArtifactRegistryTrialState::of, GitLabArtifactRegistryTrialState.ELIGIBLE));
    }
}
