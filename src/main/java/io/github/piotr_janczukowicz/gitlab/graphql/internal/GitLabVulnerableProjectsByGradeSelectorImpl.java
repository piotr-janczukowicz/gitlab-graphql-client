package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityGrade;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerableProjectsByGradeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerableProjectsByGradeSelectorImpl implements GitLabVulnerableProjectsByGradeSelector {

    private final Cursor cursor;

    GitLabVulnerableProjectsByGradeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public GitLabVulnerabilityGrade grade() {
        return cursor.requiredScalar(
                "grade", LeafType.ofEnum(GitLabVulnerabilityGrade::of, GitLabVulnerabilityGrade.A));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
