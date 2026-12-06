package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityContextSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAscpComponentSelectorImpl implements GitLabAscpComponentSelector {

    private final Cursor cursor;

    GitLabAscpComponentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencies(
            final Paging paging, final Function<GitLabAscpComponentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "dependencies",
                child -> selection.apply(new GitLabAscpComponentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String expectedUserBehavior() {
        return cursor.scalar("expectedUserBehavior", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R scan(final Function<GitLabAscpScanSelector, R> selection) {
        return cursor.requiredObject("scan", child -> selection.apply(new GitLabAscpScanSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityContext(
            final Function<GitLabAscpSecurityContextSelector, R> selection) {
        return cursor.object(
                "securityContext", child -> selection.apply(new GitLabAscpSecurityContextSelectorImpl(child)));
    }

    @Override
    public String subDirectory() {
        return cursor.requiredScalar("subDirectory", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
