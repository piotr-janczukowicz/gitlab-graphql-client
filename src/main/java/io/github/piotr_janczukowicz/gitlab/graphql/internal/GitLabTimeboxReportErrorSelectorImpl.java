package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTimeboxReportErrorSelectorImpl implements GitLabTimeboxReportErrorSelector {

    private final Cursor cursor;

    GitLabTimeboxReportErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabTimeboxReportErrorReason code() {
        return cursor.scalar(
                "code",
                LeafType.ofEnum(GitLabTimeboxReportErrorReason::of, GitLabTimeboxReportErrorReason.UNSUPPORTED));
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }
}
