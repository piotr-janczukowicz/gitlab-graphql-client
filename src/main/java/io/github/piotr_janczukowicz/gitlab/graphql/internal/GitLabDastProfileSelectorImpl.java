package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScannerProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastProfileSelectorImpl implements GitLabDastProfileSelector {

    private final Cursor cursor;

    GitLabDastProfileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branch(
            final Function<GitLabDastProfileBranchSelector, R> selection) {
        return cursor.object("branch", child -> selection.apply(new GitLabDastProfileBranchSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastPreScanVerification(
            final Function<GitLabDastPreScanVerificationSelector, R> selection) {
        return cursor.object(
                "dastPreScanVerification",
                child -> selection.apply(new GitLabDastPreScanVerificationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastProfileSchedule(
            final Function<GitLabDastProfileScheduleSelector, R> selection) {
        return cursor.object(
                "dastProfileSchedule", child -> selection.apply(new GitLabDastProfileScheduleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastScannerProfile(
            final Function<GitLabDastScannerProfileSelector, R> selection) {
        return cursor.object(
                "dastScannerProfile", child -> selection.apply(new GitLabDastScannerProfileSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastSiteProfile(
            final Function<GitLabDastSiteProfileSelector, R> selection) {
        return cursor.object("dastSiteProfile", child -> selection.apply(new GitLabDastSiteProfileSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String editPath() {
        return cursor.scalar("editPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public List<String> tagList() {
        return cursor.scalarList("tagList", LeafType.STRING);
    }
}
