package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionDesignAtVersionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionDesignAtVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionDesignsAtVersionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionDesignsAtVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignVersionSelectorImpl implements GitLabDesignVersionSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabDesignVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R designAtVersion(
            final GitLabDesignVersionDesignAtVersionFilter filter,
            final Function<GitLabDesignAtVersionSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.requiredObject(
                "designAtVersion",
                child -> selection.apply(new GitLabDesignAtVersionSelectorImpl(child)),
                Argument.of("designId", "DesignManagementDesignID", filter.designId()),
                Argument.of("filename", TYPE_STRING, filter.filename()),
                Argument.of("id", "DesignManagementDesignAtVersionID", filter.id()));
    }

    @Override
    public <R extends @Nullable Object> R designAtVersion(final Function<GitLabDesignAtVersionSelector, R> selection) {
        return designAtVersion(
                GitLabDesignVersionDesignAtVersionFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designs(
            final Paging paging, final Function<GitLabDesignSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "designs",
                child -> selection.apply(new GitLabDesignSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designsAtVersion(
            final Paging paging,
            final GitLabDesignVersionDesignsAtVersionFilter filter,
            final Function<GitLabDesignAtVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "designsAtVersion",
                child -> selection.apply(new GitLabDesignAtVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("filenames", "[String!]", filter.filenames()),
                Argument.of("ids", "[DesignManagementDesignID!]", filter.ids()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> designsAtVersion(
            final Paging paging, final Function<GitLabDesignAtVersionSelector, R> selection) {
        return designsAtVersion(
                paging,
                GitLabDesignVersionDesignsAtVersionFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String sha() {
        return cursor.requiredScalar("sha", LeafType.STRING);
    }
}
