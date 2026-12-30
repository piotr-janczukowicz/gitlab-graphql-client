package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabDuoSettingsSelectorImpl implements GitLabDuoSettingsSelector {

    private final Cursor cursor;

    GitLabDuoSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer aiGatewayTimeoutSeconds() {
        return cursor.scalar("aiGatewayTimeoutSeconds", LeafType.INT);
    }

    @Override
    public @Nullable String aiGatewayUrl() {
        return cursor.scalar("aiGatewayUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean allowAllUnixSockets() {
        return cursor.scalar("allowAllUnixSockets", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean allowProjectExtension() {
        return cursor.scalar("allowProjectExtension", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String claudeOauthApplicationId() {
        return cursor.scalar("claudeOauthApplicationId", LeafType.STRING);
    }

    @Override
    public @Nullable String duoAgentPlatformServiceUrl() {
        return cursor.scalar("duoAgentPlatformServiceUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean duoCliEnabled() {
        return cursor.scalar("duoCliEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean duoCoreFeaturesEnabled() {
        return cursor.scalar("duoCoreFeaturesEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean duoProjectMemoryEnabled() {
        return cursor.scalar("duoProjectMemoryEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean includeRecommendedAllowed() {
        return cursor.scalar("includeRecommendedAllowed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabAccessLevelEnum minimumAccessLevelEnableOnProjects() {
        return cursor.scalar(
                "minimumAccessLevelEnableOnProjects",
                LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public @Nullable GitLabAccessLevelEnum minimumAccessLevelExecute() {
        return cursor.scalar(
                "minimumAccessLevelExecute",
                LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public @Nullable GitLabAccessLevelEnum minimumAccessLevelExecuteAsync() {
        return cursor.scalar(
                "minimumAccessLevelExecuteAsync",
                LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public @Nullable GitLabAccessLevelEnum minimumAccessLevelManage() {
        return cursor.scalar(
                "minimumAccessLevelManage",
                LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public @Nullable Boolean requireSandbox() {
        return cursor.scalar("requireSandbox", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean selfHostedDuoAgentPlatformServiceSecure() {
        return cursor.scalar("selfHostedDuoAgentPlatformServiceSecure", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean webSearchEnabled() {
        return cursor.scalar("webSearchEnabled", LeafType.BOOLEAN);
    }
}
