package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabLicenseHistoryEntrySelector {

    @Nullable LocalDate activatedAt();

    @Nullable LocalDate blockChangesAt();

    @Nullable String company();

    @Nullable LocalDate createdAt();

    @Nullable String email();

    @Nullable LocalDate expiresAt();

    String id();

    @Nullable String name();

    String plan();

    @Nullable LocalDate startsAt();

    String type();

    @Nullable Integer usersInLicenseCount();
}
