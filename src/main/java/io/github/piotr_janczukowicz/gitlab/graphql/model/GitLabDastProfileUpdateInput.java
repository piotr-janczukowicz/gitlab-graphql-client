package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastProfileUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Deprecated(since = "14.5") @Nullable String fullPath,
        @Nullable GitLabDastProfileScheduleInput dastProfileSchedule,
        @Nullable String name,
        @Nullable String description,
        @Nullable String branchName,
        @Nullable String dastSiteProfileId,
        @Nullable String dastScannerProfileId,
        @Nullable Boolean runAfterUpdate,
        @Nullable List<String> tagList) {
    public GitLabDastProfileUpdateInput {
        requireNonNull(id, "id");
        tagList = ListUtils.copy(tagList);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("fullPath", fullPath)
                .value("dastProfileSchedule", dastProfileSchedule, GitLabDastProfileScheduleInput::toVariable)
                .value("name", name)
                .value("description", description)
                .value("branchName", branchName)
                .value("dastSiteProfileId", dastSiteProfileId)
                .value("dastScannerProfileId", dastScannerProfileId)
                .value("runAfterUpdate", runAfterUpdate)
                .value("tagList", tagList)
                .build();
    }
}
