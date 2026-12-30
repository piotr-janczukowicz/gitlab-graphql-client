package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMergeabilityCheckIdentifier {
    NOT_OPEN("NOT_OPEN"),
    DRAFT_STATUS("DRAFT_STATUS"),
    STATUS_CHECKS_MUST_PASS("STATUS_CHECKS_MUST_PASS"),
    JIRA_ASSOCIATION_MISSING("JIRA_ASSOCIATION_MISSING"),
    MISSING_LINKED_WORK_ITEM("MISSING_LINKED_WORK_ITEM"),
    MERGE_TIME("MERGE_TIME"),
    MERGE_REQUEST_BLOCKED("MERGE_REQUEST_BLOCKED"),
    REQUESTED_CHANGES("REQUESTED_CHANGES"),
    TITLE_REGEX("TITLE_REGEX"),
    SECURITY_POLICY_VIOLATIONS("SECURITY_POLICY_VIOLATIONS"),
    LOCKED_LFS_FILES("LOCKED_LFS_FILES"),
    DISCUSSIONS_NOT_RESOLVED("DISCUSSIONS_NOT_RESOLVED"),
    CI_MUST_PASS("CI_MUST_PASS"),
    COMMITS_STATUS("COMMITS_STATUS"),
    LOCKED_PATHS("LOCKED_PATHS"),
    NOT_APPROVED("NOT_APPROVED"),
    SECURITY_POLICY_PIPELINE_CHECK("SECURITY_POLICY_PIPELINE_CHECK"),
    NEED_REBASE("NEED_REBASE"),
    CONFLICT("CONFLICT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMergeabilityCheckIdentifier> VALUE_INDEX =
            EnumUtils.index(GitLabMergeabilityCheckIdentifier.class, GitLabMergeabilityCheckIdentifier::value);

    private final String value;

    GitLabMergeabilityCheckIdentifier(final String value) {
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
    public static GitLabMergeabilityCheckIdentifier of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
