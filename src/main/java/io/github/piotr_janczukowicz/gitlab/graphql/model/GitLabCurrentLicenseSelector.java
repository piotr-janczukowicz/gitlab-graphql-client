package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabCurrentLicenseSelector {

    @Nullable LocalDate activatedAt();

    @Nullable Integer billableUsersCount();

    @Nullable LocalDate blockChangesAt();

    @Nullable String company();

    @Nullable LocalDate createdAt();

    @Nullable String email();

    @Nullable LocalDate expiresAt();

    boolean hasGitlabCreditsAddOn();

    String id();

    @Nullable Instant lastSync();

    @Nullable Integer maximumUserCount();

    @Nullable String name();

    String plan();

    @Nullable LocalDate startsAt();

    @Nullable String subscriptionName();

    @Nullable Boolean trial();

    String type();

    @Nullable Integer usersInLicenseCount();

    @Nullable Integer usersOverLicenseCount();
}
