package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabIncidentManagementOncallShiftSelector {

    @Nullable Instant endsAt();

    <R extends @Nullable Object> @Nullable R participant(Function<GitLabOncallParticipantTypeSelector, R> selection);

    @Nullable Instant startsAt();
}
