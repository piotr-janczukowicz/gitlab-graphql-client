package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabSecretRotationInfoSelector {

    Instant createdAt();

    @Nullable Instant lastReminderAt();

    Instant nextReminderAt();

    int rotationIntervalDays();

    GitLabSecretRotationStatus status();

    Instant updatedAt();
}
