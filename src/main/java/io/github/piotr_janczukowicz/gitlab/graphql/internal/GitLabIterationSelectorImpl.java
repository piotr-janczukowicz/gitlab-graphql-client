package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationReportFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationReportFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIterationSelectorImpl implements GitLabIterationSelector {

    private final Cursor cursor;

    GitLabIterationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public @Nullable Instant dueDate() {
        return cursor.scalar("dueDate", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R iterationCadence(
            final Function<GitLabIterationCadenceSelector, R> selection) {
        return cursor.requiredObject(
                "iterationCadence", child -> selection.apply(new GitLabIterationCadenceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R report(
            final GitLabIterationReportFilter filter, final Function<GitLabTimeboxReportSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "report",
                child -> selection.apply(new GitLabTimeboxReportSelectorImpl(child)),
                Argument.of("fullPath", "String", filter.fullPath()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R report(final Function<GitLabTimeboxReportSelector, R> selection) {
        return report(GitLabIterationReportFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String scopedPath() {
        return cursor.scalar("scopedPath", LeafType.STRING);
    }

    @Override
    public @Nullable String scopedUrl() {
        return cursor.scalar("scopedUrl", LeafType.STRING);
    }

    @Override
    public int sequence() {
        return cursor.requiredScalar("sequence", LeafType.INT);
    }

    @Override
    public @Nullable Instant startDate() {
        return cursor.scalar("startDate", LeafType.INSTANT);
    }

    @Override
    public GitLabIterationState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitLabIterationState::of, GitLabIterationState.UPCOMING));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }
}
