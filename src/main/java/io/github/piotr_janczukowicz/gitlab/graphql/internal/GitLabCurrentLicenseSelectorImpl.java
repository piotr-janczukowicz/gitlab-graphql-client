package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentLicenseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabCurrentLicenseSelectorImpl implements GitLabCurrentLicenseSelector {

    private final Cursor cursor;

    GitLabCurrentLicenseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate activatedAt() {
        return cursor.scalar("activatedAt", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Integer billableUsersCount() {
        return cursor.scalar("billableUsersCount", LeafType.INT);
    }

    @Override
    public @Nullable LocalDate blockChangesAt() {
        return cursor.scalar("blockChangesAt", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable String company() {
        return cursor.scalar("company", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate createdAt() {
        return cursor.scalar("createdAt", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate expiresAt() {
        return cursor.scalar("expiresAt", LeafType.LOCAL_DATE);
    }

    @Override
    public boolean hasGitlabCreditsAddOn() {
        return cursor.requiredScalar("hasGitlabCreditsAddOn", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastSync() {
        return cursor.scalar("lastSync", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer maximumUserCount() {
        return cursor.scalar("maximumUserCount", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public String plan() {
        return cursor.requiredScalar("plan", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate startsAt() {
        return cursor.scalar("startsAt", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable String subscriptionName() {
        return cursor.scalar("subscriptionName", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean trial() {
        return cursor.scalar("trial", LeafType.BOOLEAN);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }

    @Override
    public @Nullable Integer usersInLicenseCount() {
        return cursor.scalar("usersInLicenseCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer usersOverLicenseCount() {
        return cursor.scalar("usersOverLicenseCount", LeafType.INT);
    }
}
