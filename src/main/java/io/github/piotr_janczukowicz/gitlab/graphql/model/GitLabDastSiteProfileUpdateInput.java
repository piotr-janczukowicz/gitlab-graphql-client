package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastSiteProfileUpdateInput(
        @Nullable String clientMutationId,
        String profileName,
        @Nullable String targetUrl,
        @Nullable GitLabDastTargetTypeEnum targetType,
        @Nullable GitLabDastScanMethodType scanMethod,
        @Nullable String scanFilePath,
        @Nullable String requestHeaders,
        @Nullable GitLabDastSiteProfileAuthInput auth,
        @Deprecated(since = "14.5") @Nullable String fullPath,
        String id,
        @Nullable List<String> excludedUrls,
        @Nullable List<GitLabJson> optionalVariables) {
    public GitLabDastSiteProfileUpdateInput {
        requireNonNull(profileName, "profileName");
        requireNonNull(id, "id");
        excludedUrls = ListUtils.copy(excludedUrls);
        optionalVariables = ListUtils.copy(optionalVariables);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("profileName", profileName)
                .value("targetUrl", targetUrl)
                .value("targetType", targetType, GitLabDastTargetTypeEnum::value)
                .value("scanMethod", scanMethod, GitLabDastScanMethodType::value)
                .value("scanFilePath", scanFilePath)
                .value("requestHeaders", requestHeaders)
                .value("auth", auth, GitLabDastSiteProfileAuthInput::toVariable)
                .value("fullPath", fullPath)
                .value("id", id)
                .value("excludedUrls", excludedUrls)
                .value("optionalVariables", optionalVariables)
                .build();
    }
}
