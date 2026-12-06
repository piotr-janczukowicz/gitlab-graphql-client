package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanMethodType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileAuthSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfilePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastTargetTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastSiteProfileSelectorImpl implements GitLabDastSiteProfileSelector {

    private final Cursor cursor;

    GitLabDastSiteProfileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R auth(
            final Function<GitLabDastSiteProfileAuthSelector, R> selection) {
        return cursor.object("auth", child -> selection.apply(new GitLabDastSiteProfileAuthSelectorImpl(child)));
    }

    @Override
    public @Nullable String editPath() {
        return cursor.scalar("editPath", LeafType.STRING);
    }

    @Override
    public List<String> excludedUrls() {
        return cursor.scalarList("excludedUrls", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String normalizedTargetUrl() {
        return cursor.scalar("normalizedTargetUrl", LeafType.STRING);
    }

    @Override
    public List<GitLabJson> optionalVariables() {
        return cursor.scalarList("optionalVariables", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String profileName() {
        return cursor.scalar("profileName", LeafType.STRING);
    }

    @Override
    public List<String> referencedInSecurityPolicies() {
        return cursor.scalarList("referencedInSecurityPolicies", LeafType.STRING);
    }

    @Override
    public @Nullable String requestHeaders() {
        return cursor.scalar("requestHeaders", LeafType.STRING);
    }

    @Override
    public @Nullable String scanFilePath() {
        return cursor.scalar("scanFilePath", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDastScanMethodType scanMethod() {
        return cursor.scalar(
                "scanMethod", LeafType.ofEnum(GitLabDastScanMethodType::of, GitLabDastScanMethodType.WEBSITE));
    }

    @Override
    public @Nullable GitLabDastTargetTypeEnum targetType() {
        return cursor.scalar(
                "targetType", LeafType.ofEnum(GitLabDastTargetTypeEnum::of, GitLabDastTargetTypeEnum.WEBSITE));
    }

    @Override
    public @Nullable String targetUrl() {
        return cursor.scalar("targetUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabDastSiteProfilePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabDastSiteProfilePermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant validationStartedAt() {
        return cursor.scalar("validationStartedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabDastSiteProfileValidationStatusEnum validationStatus() {
        return cursor.scalar(
                "validationStatus",
                LeafType.ofEnum(
                        GitLabDastSiteProfileValidationStatusEnum::of, GitLabDastSiteProfileValidationStatusEnum.NONE));
    }
}
