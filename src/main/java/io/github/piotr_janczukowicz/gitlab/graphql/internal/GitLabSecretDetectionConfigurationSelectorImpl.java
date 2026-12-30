package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretDetectionConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileGssMinConfidence;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileImageSuffix;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSecretDetectionConfigurationSelectorImpl implements GitLabSecretDetectionConfigurationSelector {

    private final Cursor cursor;

    GitLabSecretDetectionConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean enableGss() {
        return cursor.scalar("enableGss", LeafType.BOOLEAN);
    }

    @Override
    public List<String> excludedPaths() {
        return cursor.scalarList("excludedPaths", LeafType.STRING);
    }

    @Override
    public @Nullable String gssAnalyzerVersion() {
        return cursor.scalar("gssAnalyzerVersion", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean gssEnableGenericSecrets() {
        return cursor.scalar("gssEnableGenericSecrets", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabSecurityScanProfileGssMinConfidence gssMinConfidence() {
        return cursor.scalar(
                "gssMinConfidence",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileGssMinConfidence::of, GitLabSecurityScanProfileGssMinConfidence.LOW));
    }

    @Override
    public @Nullable Boolean historicScan() {
        return cursor.scalar("historicScan", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabSecurityScanProfileImageSuffix imageSuffix() {
        return cursor.scalar(
                "imageSuffix",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileImageSuffix::of, GitLabSecurityScanProfileImageSuffix.DEFAULT));
    }

    @Override
    public @Nullable String logOptions() {
        return cursor.scalar("logOptions", LeafType.STRING);
    }

    @Override
    public @Nullable String rulesetGitReference() {
        return cursor.scalar("rulesetGitReference", LeafType.STRING);
    }

    @Override
    public List<String> runnerTags() {
        return cursor.scalarList("runnerTags", LeafType.STRING);
    }

    @Override
    public @Nullable String secureAnalyzersPrefix() {
        return cursor.scalar("secureAnalyzersPrefix", LeafType.STRING);
    }
}
