package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementBlockedReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabSecretsManagerEntitlementSelectorImpl implements GitLabSecretsManagerEntitlementSelector {

    private final Cursor cursor;

    GitLabSecretsManagerEntitlementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean betaProgramEnded() {
        return cursor.scalar("betaProgramEnded", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean betaWindowEligible() {
        return cursor.scalar("betaWindowEligible", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabSecretsManagerEntitlementBlockedReason blockedReason() {
        return cursor.scalar(
                "blockedReason",
                LeafType.ofEnum(
                        GitLabSecretsManagerEntitlementBlockedReason::of,
                        GitLabSecretsManagerEntitlementBlockedReason.TRIAL_EXPIRED));
    }

    @Override
    public @Nullable Double creditsRemaining() {
        return cursor.scalar("creditsRemaining", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double creditsTotal() {
        return cursor.scalar("creditsTotal", LeafType.FLOAT);
    }

    @Override
    public @Nullable LocalDate gracePeriodEndDate() {
        return cursor.scalar("gracePeriodEndDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Boolean offlineFlexLicense() {
        return cursor.scalar("offlineFlexLicense", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean offlineLicense() {
        return cursor.scalar("offlineLicense", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean onDemandEnabled() {
        return cursor.scalar("onDemandEnabled", LeafType.BOOLEAN);
    }

    @Override
    public GitLabSecretsManagerEntitlementState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(
                        GitLabSecretsManagerEntitlementState::of, GitLabSecretsManagerEntitlementState.TRIAL_ELIGIBLE));
    }

    @Override
    public @Nullable Instant trialExpiresAt() {
        return cursor.scalar("trialExpiresAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant trialStartedAt() {
        return cursor.scalar("trialStartedAt", LeafType.INSTANT);
    }
}
