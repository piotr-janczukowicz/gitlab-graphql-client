package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallRotationCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String scheduleIid,
        String name,
        GitLabOncallRotationDateInputType startsAt,
        @Nullable GitLabOncallRotationDateInputType endsAt,
        GitLabOncallRotationLengthInputType rotationLength,
        @Nullable GitLabOncallRotationActivePeriodInputType activePeriod,
        List<GitLabOncallUserInputType> participants) {
    public GitLabOncallRotationCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(scheduleIid, "scheduleIid");
        requireNonNull(name, "name");
        requireNonNull(startsAt, "startsAt");
        requireNonNull(rotationLength, "rotationLength");
        participants = ListUtils.copyOf(participants, "participants");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("scheduleIid", scheduleIid)
                .value("name", name)
                .value("startsAt", startsAt, GitLabOncallRotationDateInputType::toVariable)
                .value("endsAt", endsAt, GitLabOncallRotationDateInputType::toVariable)
                .value("rotationLength", rotationLength, GitLabOncallRotationLengthInputType::toVariable)
                .value("activePeriod", activePeriod, GitLabOncallRotationActivePeriodInputType::toVariable)
                .values("participants", participants, GitLabOncallUserInputType::toVariable)
                .build();
    }
}
