package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceEnvironmentHealthSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdEnvironmentApplicationSelectorImpl implements GitLabCdEnvironmentApplicationSelector {

    private final Cursor cursor;

    GitLabCdEnvironmentApplicationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R application(
            final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.object("application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> serviceEnvironmentHealths(
            final Paging paging, final Function<GitLabCdServiceEnvironmentHealthSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "serviceEnvironmentHealths",
                child -> selection.apply(new GitLabCdServiceEnvironmentHealthSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int servicesCount() {
        return cursor.requiredScalar("servicesCount", LeafType.INT);
    }
}
