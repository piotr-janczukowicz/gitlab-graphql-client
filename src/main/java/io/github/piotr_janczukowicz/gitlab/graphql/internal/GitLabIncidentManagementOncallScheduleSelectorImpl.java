package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallRotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIncidentManagementOncallScheduleSelectorImpl
        implements GitLabIncidentManagementOncallScheduleSelector {

    private final Cursor cursor;

    GitLabIncidentManagementOncallScheduleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> oncallUsers(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.list("oncallUsers", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rotation(
            final String id, final Function<GitLabIncidentManagementOncallRotationSelector, R> selection) {
        requireNonNull(id, "id");
        return cursor.object(
                "rotation",
                child -> selection.apply(new GitLabIncidentManagementOncallRotationSelectorImpl(child)),
                Argument.of("id", "IncidentManagementOncallRotationID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rotations(
            final Paging paging, final Function<GitLabIncidentManagementOncallRotationSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "rotations",
                child -> selection.apply(new GitLabIncidentManagementOncallRotationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String timezone() {
        return cursor.requiredScalar("timezone", LeafType.STRING);
    }
}
