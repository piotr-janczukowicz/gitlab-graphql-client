package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastSiteProfileCreateInput(
        @Nullable String clientMutationId,
        String profileName,
        @Nullable String targetUrl,
        @Nullable GitLabDastTargetTypeEnum targetType,
        @Nullable GitLabDastScanMethodType scanMethod,
        @Nullable String scanFilePath,
        @Nullable String requestHeaders,
        @Nullable GitLabDastSiteProfileAuthInput auth,
        String fullPath,
        @Nullable List<String> excludedUrls,
        @Nullable List<GitLabJson> optionalVariables) {
    public GitLabDastSiteProfileCreateInput {
        requireNonNull(profileName, "profileName");
        requireNonNull(fullPath, "fullPath");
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
                .value("excludedUrls", excludedUrls)
                .value("optionalVariables", optionalVariables)
                .build();
    }
}
