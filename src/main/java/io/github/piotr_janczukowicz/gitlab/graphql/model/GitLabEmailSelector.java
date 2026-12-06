package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabEmailSelector {

    @Nullable Instant confirmedAt();

    Instant createdAt();

    String email();

    String id();

    Instant updatedAt();
}
