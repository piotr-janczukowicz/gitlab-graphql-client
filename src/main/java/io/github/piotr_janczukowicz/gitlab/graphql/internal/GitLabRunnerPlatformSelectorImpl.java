package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerArchitectureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerPlatformSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabRunnerPlatformSelectorImpl implements GitLabRunnerPlatformSelector {

    private final Cursor cursor;

    GitLabRunnerPlatformSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> architectures(
            final Paging paging, final Function<GitLabRunnerArchitectureSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "architectures",
                child -> selection.apply(new GitLabRunnerArchitectureSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String humanReadableName() {
        return cursor.requiredScalar("humanReadableName", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
