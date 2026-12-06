package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabNamespacesLinkPathsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String autocompleteAwardEmojisPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String calendarPath();

    @Nullable String contributionGuidePath();

    @Nullable String emailsHelpPagePath();

    @Nullable String epicsList();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String epicsListPath();

    @Nullable String groupIssues();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String groupPath();

    @Nullable String issuesList();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String issuesListPath();

    @Nullable String issuesSettings();

    @Nullable String labelsFetch();

    @Nullable String labelsManage();

    @Nullable String markdownHelpPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String namespaceFullPath();

    <R extends @Nullable Object> List<R> newCommentTemplate(Function<GitLabCommentTemplatePathSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String newIssuePath();

    @Nullable String newProject();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String newTrialPath();

    @Nullable String quickActionsHelpPath();

    @Nullable String register();

    @Nullable String reportAbuse();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String rssPath();

    @Nullable String signIn();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String userExportEmail();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
