package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTestReportSelectorImpl implements GitLabTestReportSelector {

    private final Cursor cursor;

    GitLabTestReportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabTestReportState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitLabTestReportState::of, GitLabTestReportState.PASSED));
    }

    @Override
    public @Nullable Boolean usesLegacyIid() {
        return cursor.scalar("usesLegacyIid", LeafType.BOOLEAN);
    }
}
