package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDetailedMergeStatus {
    UNCHECKED("UNCHECKED"),
    CHECKING("CHECKING"),
    MERGEABLE("MERGEABLE"),
    COMMITS_STATUS("COMMITS_STATUS"),
    CI_MUST_PASS("CI_MUST_PASS"),
    CI_STILL_RUNNING("CI_STILL_RUNNING"),
    DISCUSSIONS_NOT_RESOLVED("DISCUSSIONS_NOT_RESOLVED"),
    DRAFT_STATUS("DRAFT_STATUS"),
    NOT_OPEN("NOT_OPEN"),
    NOT_APPROVED("NOT_APPROVED"),
    BLOCKED_STATUS("BLOCKED_STATUS"),
    EXTERNAL_STATUS_CHECKS("EXTERNAL_STATUS_CHECKS"),
    PREPARING("PREPARING"),
    JIRA_ASSOCIATION("JIRA_ASSOCIATION"),
    @Experimental
    MISSING_LINKED_WORK_ITEM("MISSING_LINKED_WORK_ITEM"),
    CONFLICT("CONFLICT"),
    NEED_REBASE("NEED_REBASE"),
    APPROVALS_SYNCING("APPROVALS_SYNCING"),
    LOCKED_PATHS("LOCKED_PATHS"),
    LOCKED_LFS_FILES("LOCKED_LFS_FILES"),
    MERGE_TIME("MERGE_TIME"),
    SECURITY_POLICIES_VIOLATIONS("SECURITY_POLICIES_VIOLATIONS"),
    TITLE_NOT_MATCHING("TITLE_NOT_MATCHING"),
    REQUESTED_CHANGES("REQUESTED_CHANGES"),
    SECURITY_POLICY_PIPELINE_CHECK("SECURITY_POLICY_PIPELINE_CHECK"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDetailedMergeStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDetailedMergeStatus.class, GitLabDetailedMergeStatus::value);

    private final String value;

    GitLabDetailedMergeStatus(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabDetailedMergeStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
