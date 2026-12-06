package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastProfileCreateInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable GitLabDastProfileScheduleInput dastProfileSchedule,
        String name,
        @Nullable String description,
        @Nullable String branchName,
        String dastSiteProfileId,
        String dastScannerProfileId,
        @Nullable Boolean runAfterCreate,
        @Nullable List<String> tagList) {
    public GitLabDastProfileCreateInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(name, "name");
        requireNonNull(dastSiteProfileId, "dastSiteProfileId");
        requireNonNull(dastScannerProfileId, "dastScannerProfileId");
        tagList = ListUtils.copy(tagList);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("dastProfileSchedule", dastProfileSchedule, GitLabDastProfileScheduleInput::toVariable)
                .value("name", name)
                .value("description", description)
                .value("branchName", branchName)
                .value("dastSiteProfileId", dastSiteProfileId)
                .value("dastScannerProfileId", dastScannerProfileId)
                .value("runAfterCreate", runAfterCreate)
                .value("tagList", tagList)
                .build();
    }
}
