package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomerRelationsOrganizationSelector {

    boolean active();

    Instant createdAt();

    @Nullable Double defaultRate();

    @Nullable String description();

    String id();

    String name();

    Instant updatedAt();
}
