package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceHtmlSummaryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceHtmlSummaryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;

final class GitLabCiJobTraceSelectorImpl implements GitLabCiJobTraceSelector {

    private final Cursor cursor;

    GitLabCiJobTraceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String htmlSummary(final GitLabCiJobTraceHtmlSummaryFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar(
                "htmlSummary", LeafType.STRING, Argument.of("lastLines", "Int", filter.lastLines()));
    }

    @Override
    public String htmlSummary() {
        return htmlSummary(GitLabCiJobTraceHtmlSummaryFilterBuilder.builder().build());
    }

    @Override
    public BigInteger size() {
        return cursor.requiredScalar("size", LeafType.BIG_INTEGER);
    }
}
