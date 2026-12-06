package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStagesFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamSelectorImpl implements GitLabValueStreamSelector {

    private final Cursor cursor;

    GitLabValueStreamSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.requiredObject("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> stages(
            final GitLabValueStreamStagesFilter filter, final Function<GitLabValueStreamStageSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "stages",
                child -> selection.apply(new GitLabValueStreamStageSelectorImpl(child)),
                Argument.of("id", "ID", filter.id()));
    }

    @Override
    public <R extends @Nullable Object> List<R> stages(final Function<GitLabValueStreamStageSelector, R> selection) {
        return stages(GitLabValueStreamStagesFilterBuilder.builder().build(), selection);
    }
}
