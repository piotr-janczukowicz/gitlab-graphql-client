package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabUserStatusSelector {

    GitLabAvailabilityEnum availability();

    @Nullable Instant clearStatusAt();

    boolean disabledForDuoUsage();

    @Nullable String disabledForDuoUsageReason();

    @Nullable String emoji();

    @Nullable String message();

    @Nullable String messageHtml();
}
