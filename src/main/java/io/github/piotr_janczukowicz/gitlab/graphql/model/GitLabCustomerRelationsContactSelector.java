package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomerRelationsContactSelector {

    boolean active();

    Instant createdAt();

    @Nullable String description();

    @Nullable String email();

    String firstName();

    String id();

    String lastName();

    <R extends @Nullable Object> @Nullable R organization(
            Function<GitLabCustomerRelationsOrganizationSelector, R> selection);

    @Nullable String phone();

    Instant updatedAt();
}
