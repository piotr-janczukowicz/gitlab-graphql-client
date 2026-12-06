package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabSubscriptionFutureEntrySelector {

    @Nullable String company();

    @Nullable String email();

    @Nullable LocalDate expiresAt();

    @Nullable String name();

    String plan();

    @Nullable LocalDate startsAt();

    String type();

    @Nullable Integer usersInLicenseCount();
}
