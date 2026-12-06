package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserContributionCalendarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserContributionDaySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserContributionCalendarSelectorImpl implements GitLabUserContributionCalendarSelector {

    private final Cursor cursor;

    GitLabUserContributionCalendarSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> days(final Function<GitLabUserContributionDaySelector, R> selection) {
        return cursor.requiredList("days", child -> selection.apply(new GitLabUserContributionDaySelectorImpl(child)));
    }

    @Override
    public String timezone() {
        return cursor.requiredScalar("timezone", LeafType.STRING);
    }

    @Override
    public int totalCount() {
        return cursor.requiredScalar("totalCount", LeafType.INT);
    }

    @Override
    public int utcOffset() {
        return cursor.requiredScalar("utcOffset", LeafType.INT);
    }
}
