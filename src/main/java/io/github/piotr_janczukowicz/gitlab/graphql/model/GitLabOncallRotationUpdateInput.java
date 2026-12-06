package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallRotationUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable GitLabOncallRotationDateInputType startsAt,
        @Nullable GitLabOncallRotationDateInputType endsAt,
        @Nullable GitLabOncallRotationLengthInputType rotationLength,
        @Nullable GitLabOncallRotationActivePeriodInputType activePeriod,
        @Nullable List<GitLabOncallUserInputType> participants) {
    public GitLabOncallRotationUpdateInput {
        requireNonNull(id, "id");
        participants = ListUtils.copy(participants);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("startsAt", startsAt, GitLabOncallRotationDateInputType::toVariable)
                .value("endsAt", endsAt, GitLabOncallRotationDateInputType::toVariable)
                .value("rotationLength", rotationLength, GitLabOncallRotationLengthInputType::toVariable)
                .value("activePeriod", activePeriod, GitLabOncallRotationActivePeriodInputType::toVariable)
                .values("participants", participants, GitLabOncallUserInputType::toVariable)
                .build();
    }
}
