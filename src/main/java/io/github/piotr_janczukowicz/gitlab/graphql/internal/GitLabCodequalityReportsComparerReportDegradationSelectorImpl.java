package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityDegradationSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportDegradationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCodequalityReportsComparerReportDegradationSelectorImpl
        implements GitLabCodequalityReportsComparerReportDegradationSelector {

    private final Cursor cursor;

    GitLabCodequalityReportsComparerReportDegradationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String engineName() {
        return cursor.scalar("engineName", LeafType.STRING);
    }

    @Override
    public String filePath() {
        return cursor.requiredScalar("filePath", LeafType.STRING);
    }

    @Override
    public String fingerprint() {
        return cursor.requiredScalar("fingerprint", LeafType.STRING);
    }

    @Override
    public int line() {
        return cursor.requiredScalar("line", LeafType.INT);
    }

    @Override
    public GitLabCodeQualityDegradationSeverity severity() {
        return cursor.requiredScalar(
                "severity",
                LeafType.ofEnum(
                        GitLabCodeQualityDegradationSeverity::of, GitLabCodeQualityDegradationSeverity.BLOCKER));
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
