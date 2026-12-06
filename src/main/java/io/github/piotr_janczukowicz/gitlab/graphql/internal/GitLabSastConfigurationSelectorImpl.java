package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileAdvancedSastPartialScan;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileImageSuffix;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSastConfigurationSelectorImpl implements GitLabSastConfigurationSelector {

    private final Cursor cursor;

    GitLabSastConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabSecurityScanProfileAdvancedSastPartialScan advancedSastPartialScan() {
        return cursor.scalar(
                "advancedSastPartialScan",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileAdvancedSastPartialScan::of,
                        GitLabSecurityScanProfileAdvancedSastPartialScan.DIFFERENTIAL));
    }

    @Override
    public @Nullable String analyzerImageTag() {
        return cursor.scalar("analyzerImageTag", LeafType.STRING);
    }

    @Override
    public List<String> excludedAnalyzers() {
        return cursor.scalarList("excludedAnalyzers", LeafType.STRING);
    }

    @Override
    public List<String> excludedPaths() {
        return cursor.scalarList("excludedPaths", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean gitlabAdvSastIncrScan() {
        return cursor.scalar("gitlabAdvSastIncrScan", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabSecurityScanProfileImageSuffix imageSuffix() {
        return cursor.scalar(
                "imageSuffix",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileImageSuffix::of, GitLabSecurityScanProfileImageSuffix.DEFAULT));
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
