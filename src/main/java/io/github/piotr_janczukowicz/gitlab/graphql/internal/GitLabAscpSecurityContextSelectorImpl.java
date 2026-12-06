package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityBoundary;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityGuidelineSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAscpSecurityContextSelectorImpl implements GitLabAscpSecurityContextSelector {

    private final Cursor cursor;

    GitLabAscpSecurityContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String authenticationModel() {
        return cursor.scalar("authenticationModel", LeafType.STRING);
    }

    @Override
    public @Nullable String authorizationModel() {
        return cursor.scalar("authorizationModel", LeafType.STRING);
    }

    @Override
    public @Nullable String dataSensitivity() {
        return cursor.scalar("dataSensitivity", LeafType.STRING);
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
    public List<GitLabAscpSecurityBoundary> securityBoundary() {
        return cursor.requiredScalarList(
                "securityBoundary",
                LeafType.ofEnum(GitLabAscpSecurityBoundary::of, GitLabAscpSecurityBoundary.NETWORK_ACCESS));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityGuidelines(
            final Paging paging, final Function<GitLabAscpSecurityGuidelineSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "securityGuidelines",
                child -> selection.apply(new GitLabAscpSecurityGuidelineSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }
}
