package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDesignAtVersionSelectorImpl implements GitLabDesignAtVersionSelector {

    private final Cursor cursor;

    GitLabDesignAtVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R design(final Function<GitLabDesignSelector, R> selection) {
        return cursor.requiredObject("design", child -> selection.apply(new GitLabDesignSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R diffRefs(final Function<GitLabDiffRefsSelector, R> selection) {
        return cursor.requiredObject("diffRefs", child -> selection.apply(new GitLabDiffRefsSelectorImpl(child)));
    }

    @Override
    public GitLabDesignVersionEvent event() {
        return cursor.requiredScalar(
                "event", LeafType.ofEnum(GitLabDesignVersionEvent::of, GitLabDesignVersionEvent.NONE));
    }

    @Override
    public String filename() {
        return cursor.requiredScalar("filename", LeafType.STRING);
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String image() {
        return cursor.requiredScalar("image", LeafType.STRING);
    }

    @Override
    public @Nullable String imageV432x230() {
        return cursor.scalar("imageV432x230", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public int notesCount() {
        return cursor.requiredScalar("notesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R version(final Function<GitLabDesignVersionSelector, R> selection) {
        return cursor.requiredObject("version", child -> selection.apply(new GitLabDesignVersionSelectorImpl(child)));
    }
}
