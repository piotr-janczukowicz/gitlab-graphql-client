package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialCreditsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialNotEligibleReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialOfferSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralTrialSelectorImpl implements GitLabArtifactCentralTrialSelector {

    private final Cursor cursor;

    GitLabArtifactCentralTrialSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R credits(
            final Function<GitLabArtifactCentralTrialCreditsSelector, R> selection) {
        return cursor.object(
                "credits", child -> selection.apply(new GitLabArtifactCentralTrialCreditsSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate expiresOn() {
        return cursor.scalar("expiresOn", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable GitLabArtifactCentralTrialNotEligibleReason notEligibleReason() {
        return cursor.scalar(
                "notEligibleReason",
                LeafType.ofEnum(
                        GitLabArtifactCentralTrialNotEligibleReason::of,
                        GitLabArtifactCentralTrialNotEligibleReason.NO_TOP_LEVEL_GROUP));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R offer(
            final Function<GitLabArtifactCentralTrialOfferSelector, R> selection) {
        return cursor.object("offer", child -> selection.apply(new GitLabArtifactCentralTrialOfferSelectorImpl(child)));
    }

    @Override
    public GitLabArtifactCentralTrialState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(GitLabArtifactCentralTrialState::of, GitLabArtifactCentralTrialState.ELIGIBLE));
    }
}
