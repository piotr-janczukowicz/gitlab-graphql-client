package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserCoreSelector {

    <R extends @Nullable Object> Connection<R> achievementCounts(
            Paging paging, Function<GitLabUserAchievementCountSelector, R> selection);

    @Nullable Boolean active();

    <R extends @Nullable Object> Connection<R> assignedMergeRequests(
            Paging paging,
            GitLabUserCoreAssignedMergeRequestsFilter filter,
            Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignedMergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> authoredMergeRequests(
            Paging paging,
            GitLabUserCoreAuthoredMergeRequestsFilter filter,
            Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> authoredMergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    @Nullable String avatarUrl();

    @Nullable String bio();

    boolean bot();

    <R extends @Nullable Object> Connection<R> callouts(
            Paging paging, Function<GitLabUserCalloutSelector, R> selection);

    @Nullable String commitEmail();

    @Nullable Boolean compositeIdentityEnforced();

    <R extends @Nullable Object> Connection<R> contributedProjects(
            Paging paging,
            GitLabUserCoreContributedProjectsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> contributedProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R contributionCalendar(
            Function<GitLabUserContributionCalendarSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> List<R> customAttributes(Function<GitLabCustomAttributeSelector, R> selection);

    @Nullable String discord();

    <R extends @Nullable Object> @Nullable R duoStatus(Function<GitLabUserDuoStatusSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "13.7")
    @Nullable String email();

    <R extends @Nullable Object> Connection<R> emails(Paging paging, Function<GitLabEmailSelector, R> selection);

    <R extends @Nullable Object> Connection<R> events(
            Paging paging, GitLabUserCoreEventsFilter filter, Function<GitLabEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> events(Paging paging, Function<GitLabEventSelector, R> selection);

    @Nullable String github();

    @Nullable Boolean gitpodEnabled();

    <R extends @Nullable Object> Connection<R> groupCallouts(
            Paging paging, Function<GitLabUserGroupCalloutSelector, R> selection);

    @Nullable Integer groupCount(GitLabUserCoreGroupCountFilter filter);

    @Nullable Integer groupCount();

    <R extends @Nullable Object> Connection<R> groupMemberships(
            Paging paging, Function<GitLabGroupMemberSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(
            Paging paging, GitLabUserCoreGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(Paging paging, Function<GitLabGroupSelector, R> selection);

    @Nullable Boolean human();

    String id();

    <R extends @Nullable Object> @Nullable R ide(Function<GitLabIdeSelector, R> selection);

    @Nullable String jobTitle();

    @Nullable LocalDate lastActivityOn();

    @Nullable String linkedin();

    @Nullable String location();

    String name();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> namespaceCommitEmails(
            Paging paging, Function<GitLabNamespaceCommitEmailSelector, R> selection);

    @Nullable String organization();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, GitLabUserCoreOrganizationsFilter filter, Function<GitLabOrganizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, Function<GitLabOrganizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> personalAccessTokens(
            Paging paging,
            GitLabUserCorePersonalAccessTokensFilter filter,
            Function<GitLabPersonalAccessTokenSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> personalAccessTokens(
            Paging paging, Function<GitLabPersonalAccessTokenSelector, R> selection);

    @Nullable String preferencesGitpodPath();

    @Nullable String profileEnableGitpodPath();

    @Nullable Integer projectCount(GitLabUserCoreProjectCountFilter filter);

    @Nullable Integer projectCount();

    <R extends @Nullable Object> Connection<R> projectMemberships(
            Paging paging, Function<GitLabProjectMemberSelector, R> selection);

    @Nullable String pronouns();

    @Nullable String publicEmail();

    <R extends @Nullable Object> Connection<R> reviewRequestedMergeRequests(
            Paging paging,
            GitLabUserCoreReviewRequestedMergeRequestsFilter filter,
            Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviewRequestedMergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> savedReplies(
            Paging paging, Function<GitLabSavedReplySelector, R> selection);

    <R extends @Nullable Object> @Nullable R savedReply(String id, Function<GitLabSavedReplySelector, R> selection);

    <R extends @Nullable Object> Connection<R> snippets(
            Paging paging, GitLabUserCoreSnippetsFilter filter, Function<GitLabSnippetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> snippets(Paging paging, Function<GitLabSnippetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> starredProjects(
            Paging paging, GitLabUserCoreStarredProjectsFilter filter, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> starredProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    GitLabUserState state();

    <R extends @Nullable Object> @Nullable R status(Function<GitLabUserStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(
            Paging paging, GitLabUserCoreTimelogsFilter filter, Function<GitLabTimelogSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelogs(Paging paging, Function<GitLabTimelogSelector, R> selection);

    <R extends @Nullable Object> Connection<R> todos(
            Paging paging, GitLabUserCoreTodosFilter filter, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> todos(Paging paging, Function<GitLabTodoSelector, R> selection);

    @Nullable String twitter();

    GitLabUserType type();

    <R extends @Nullable Object> Connection<R> userAchievements(
            Paging paging,
            GitLabUserCoreUserAchievementsFilter filter,
            Function<GitLabUserAchievementSelector, R> selection);

    <R extends @Nullable Object> Connection<R> userAchievements(
            Paging paging, Function<GitLabUserAchievementSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabUserPermissionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userPreferences(Function<GitLabUserPreferencesSelector, R> selection);

    String username();

    String webPath();

    String webUrl();

    <R extends @Nullable Object> Connection<R> workspaces(
            Paging paging, GitLabUserCoreWorkspacesFilter filter, Function<GitLabWorkspaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workspaces(
            Paging paging, Function<GitLabWorkspaceSelector, R> selection);
}
