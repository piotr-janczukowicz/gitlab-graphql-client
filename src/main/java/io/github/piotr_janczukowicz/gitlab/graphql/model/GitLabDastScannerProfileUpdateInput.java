package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastScannerProfileUpdateInput(
        @Nullable String clientMutationId,
        @Deprecated(since = "14.5") @Nullable String fullPath,
        String id,
        String profileName,
        Integer spiderTimeout,
        Integer targetTimeout,
        @Nullable GitLabDastScanTypeEnum scanType,
        @Nullable Boolean useAjaxSpider,
        @Nullable Boolean showDebugMessages,
        @Deprecated(since = "15.8") @Nullable List<String> tagList) {
    public GitLabDastScannerProfileUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(profileName, "profileName");
        requireNonNull(spiderTimeout, "spiderTimeout");
        requireNonNull(targetTimeout, "targetTimeout");
        tagList = ListUtils.copy(tagList);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("id", id)
                .value("profileName", profileName)
                .value("spiderTimeout", spiderTimeout)
                .value("targetTimeout", targetTimeout)
                .value("scanType", scanType, GitLabDastScanTypeEnum::value)
                .value("useAjaxSpider", useAjaxSpider)
                .value("showDebugMessages", showDebugMessages)
                .value("tagList", tagList)
                .build();
    }
}
