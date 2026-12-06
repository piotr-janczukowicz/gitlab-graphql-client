package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastScannerProfileCreateInput(
        @Nullable String clientMutationId,
        String fullPath,
        String profileName,
        @Nullable Integer spiderTimeout,
        @Nullable Integer targetTimeout,
        @Nullable GitLabDastScanTypeEnum scanType,
        @Nullable Boolean useAjaxSpider,
        @Nullable Boolean showDebugMessages,
        @Deprecated(since = "15.8") @Nullable List<String> tagList) {
    public GitLabDastScannerProfileCreateInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(profileName, "profileName");
        tagList = ListUtils.copy(tagList);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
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
