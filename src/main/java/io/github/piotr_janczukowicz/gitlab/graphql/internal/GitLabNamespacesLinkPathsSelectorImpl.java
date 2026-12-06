package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommentTemplatePathSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacesLinkPathsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespacesLinkPathsSelectorImpl implements GitLabNamespacesLinkPathsSelector {

    private final Cursor cursor;

    GitLabNamespacesLinkPathsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String autocompleteAwardEmojisPath() {
        return cursor.scalar("autocompleteAwardEmojisPath", LeafType.STRING);
    }

    @Override
    public @Nullable String calendarPath() {
        return cursor.scalar("calendarPath", LeafType.STRING);
    }

    @Override
    public @Nullable String contributionGuidePath() {
        return cursor.scalar("contributionGuidePath", LeafType.STRING);
    }

    @Override
    public @Nullable String emailsHelpPagePath() {
        return cursor.scalar("emailsHelpPagePath", LeafType.STRING);
    }

    @Override
    public @Nullable String epicsList() {
        return cursor.scalar("epicsList", LeafType.STRING);
    }

    @Override
    public @Nullable String epicsListPath() {
        return cursor.scalar("epicsListPath", LeafType.STRING);
    }

    @Override
    public @Nullable String groupIssues() {
        return cursor.scalar("groupIssues", LeafType.STRING);
    }

    @Override
    public @Nullable String groupPath() {
        return cursor.scalar("groupPath", LeafType.STRING);
    }

    @Override
    public @Nullable String issuesList() {
        return cursor.scalar("issuesList", LeafType.STRING);
    }

    @Override
    public @Nullable String issuesListPath() {
        return cursor.scalar("issuesListPath", LeafType.STRING);
    }

    @Override
    public @Nullable String issuesSettings() {
        return cursor.scalar("issuesSettings", LeafType.STRING);
    }

    @Override
    public @Nullable String labelsFetch() {
        return cursor.scalar("labelsFetch", LeafType.STRING);
    }

    @Override
    public @Nullable String labelsManage() {
        return cursor.scalar("labelsManage", LeafType.STRING);
    }

    @Override
    public @Nullable String markdownHelpPath() {
        return cursor.scalar("markdownHelpPath", LeafType.STRING);
    }

    @Override
    public @Nullable String namespaceFullPath() {
        return cursor.scalar("namespaceFullPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> newCommentTemplate(
            final Function<GitLabCommentTemplatePathSelector, R> selection) {
        return cursor.list(
                "newCommentTemplate", child -> selection.apply(new GitLabCommentTemplatePathSelectorImpl(child)));
    }

    @Override
    public @Nullable String newIssuePath() {
        return cursor.scalar("newIssuePath", LeafType.STRING);
    }

    @Override
    public @Nullable String newProject() {
        return cursor.scalar("newProject", LeafType.STRING);
    }

    @Override
    public @Nullable String newTrialPath() {
        return cursor.scalar("newTrialPath", LeafType.STRING);
    }

    @Override
    public @Nullable String quickActionsHelpPath() {
        return cursor.scalar("quickActionsHelpPath", LeafType.STRING);
    }

    @Override
    public @Nullable String register() {
        return cursor.scalar("register", LeafType.STRING);
    }

    @Override
    public @Nullable String reportAbuse() {
        return cursor.scalar("reportAbuse", LeafType.STRING);
    }

    @Override
    public @Nullable String rssPath() {
        return cursor.scalar("rssPath", LeafType.STRING);
    }

    @Override
    public @Nullable String signIn() {
        return cursor.scalar("signIn", LeafType.STRING);
    }

    @Override
    public @Nullable String userExportEmail() {
        return cursor.scalar("userExportEmail", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabNamespacesLinkPathsSelector.class, type, selection);
    }
}
