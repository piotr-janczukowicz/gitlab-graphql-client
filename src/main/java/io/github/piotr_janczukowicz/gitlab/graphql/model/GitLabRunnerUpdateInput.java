package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabRunnerUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable String maintenanceNote,
        @Nullable Integer maximumTimeout,
        @Nullable GitLabCiRunnerAccessLevel accessLevel,
        @Nullable Boolean paused,
        @Nullable Boolean locked,
        @Nullable Boolean runUntagged,
        @Nullable List<String> tagList,
        String id,
        @Deprecated(since = "14.8") @Nullable Boolean active,
        @Nullable List<String> associatedProjects,
        @Experimental @Nullable Double publicProjectsMinutesCostFactor,
        @Experimental @Nullable Double privateProjectsMinutesCostFactor) {
    public GitLabRunnerUpdateInput {
        tagList = ListUtils.copy(tagList);
        requireNonNull(id, "id");
        associatedProjects = ListUtils.copy(associatedProjects);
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
                .value("id", id)
                .value("active", active)
                .value("associatedProjects", associatedProjects)
                .value("publicProjectsMinutesCostFactor", publicProjectsMinutesCostFactor)
                .value("privateProjectsMinutesCostFactor", privateProjectsMinutesCostFactor)
                .build();
    }
}
