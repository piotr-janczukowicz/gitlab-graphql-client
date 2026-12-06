package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabRunnerCreateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable String maintenanceNote,
        @Nullable Integer maximumTimeout,
        @Nullable GitLabCiRunnerAccessLevel accessLevel,
        @Nullable Boolean paused,
        @Nullable Boolean locked,
        @Nullable Boolean runUntagged,
        @Nullable List<String> tagList,
        GitLabCiRunnerType runnerType,
        @Nullable String groupId,
        @Nullable String projectId,
        @Experimental @Nullable Double publicProjectsMinutesCostFactor,
        @Experimental @Nullable Double privateProjectsMinutesCostFactor,
        @Nullable Instant tokenExpiresAt,
        @Experimental @Nullable Instant tokenRotationDeadline) {
    public GitLabRunnerCreateInput {
        tagList = ListUtils.copy(tagList);
        requireNonNull(runnerType, "runnerType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("maintenanceNote", maintenanceNote)
                .value("maximumTimeout", maximumTimeout)
                .value("accessLevel", accessLevel, GitLabCiRunnerAccessLevel::value)
                .value("paused", paused)
                .value("locked", locked)
                .value("runUntagged", runUntagged)
                .value("tagList", tagList)
                .value("runnerType", runnerType, GitLabCiRunnerType::value)
                .value("groupId", groupId)
                .value("projectId", projectId)
                .value("publicProjectsMinutesCostFactor", publicProjectsMinutesCostFactor)
                .value("privateProjectsMinutesCostFactor", privateProjectsMinutesCostFactor)
                .value("tokenExpiresAt", tokenExpiresAt, Object::toString)
                .value("tokenRotationDeadline", tokenRotationDeadline, Object::toString)
                .build();
    }
}
