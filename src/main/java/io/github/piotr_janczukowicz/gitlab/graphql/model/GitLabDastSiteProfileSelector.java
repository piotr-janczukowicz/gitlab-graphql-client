package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDastSiteProfileSelector {

    <R extends @Nullable Object> @Nullable R auth(Function<GitLabDastSiteProfileAuthSelector, R> selection);

    @Nullable String editPath();

    List<String> excludedUrls();

    String id();

    @Nullable String normalizedTargetUrl();

    List<GitLabJson> optionalVariables();

    @Nullable String profileName();

    List<String> referencedInSecurityPolicies();

    @Nullable String requestHeaders();

    @Nullable String scanFilePath();

    @Nullable GitLabDastScanMethodType scanMethod();

    @Nullable GitLabDastTargetTypeEnum targetType();

    @Nullable String targetUrl();

    <R extends @Nullable Object> R userPermissions(Function<GitLabDastSiteProfilePermissionsSelector, R> selection);

    @Nullable Instant validationStartedAt();

    @Nullable GitLabDastSiteProfileValidationStatusEnum validationStatus();
}
