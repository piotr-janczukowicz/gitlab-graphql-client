package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScannerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScannersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabSecurityScannersSelectorImpl implements GitLabSecurityScannersSelector {

    private final Cursor cursor;

    GitLabSecurityScannersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitLabSecurityScannerType> available() {
        return cursor.scalarList(
                "available", LeafType.ofEnum(GitLabSecurityScannerType::of, GitLabSecurityScannerType.SAST));
    }

    @Override
    public List<GitLabSecurityScannerType> enabled() {
        return cursor.scalarList(
                "enabled", LeafType.ofEnum(GitLabSecurityScannerType::of, GitLabSecurityScannerType.SAST));
    }

    @Override
    public List<GitLabSecurityScannerType> pipelineRun() {
        return cursor.scalarList(
                "pipelineRun", LeafType.ofEnum(GitLabSecurityScannerType::of, GitLabSecurityScannerType.SAST));
    }
}
