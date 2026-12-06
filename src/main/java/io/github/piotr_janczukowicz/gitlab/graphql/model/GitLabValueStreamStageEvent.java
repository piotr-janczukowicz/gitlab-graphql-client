package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabValueStreamStageEvent {
    ISSUE_CREATED("ISSUE_CREATED"),
    ISSUE_FIRST_MENTIONED_IN_COMMIT("ISSUE_FIRST_MENTIONED_IN_COMMIT"),
    ISSUE_DEPLOYED_TO_PRODUCTION("ISSUE_DEPLOYED_TO_PRODUCTION"),
    MERGE_REQUEST_CREATED("MERGE_REQUEST_CREATED"),
    MERGE_REQUEST_FIRST_DEPLOYED_TO_PRODUCTION("MERGE_REQUEST_FIRST_DEPLOYED_TO_PRODUCTION"),
    MERGE_REQUEST_LAST_BUILD_FINISHED("MERGE_REQUEST_LAST_BUILD_FINISHED"),
    MERGE_REQUEST_LAST_BUILD_STARTED("MERGE_REQUEST_LAST_BUILD_STARTED"),
    MERGE_REQUEST_MERGED("MERGE_REQUEST_MERGED"),
    CODE_STAGE_START("CODE_STAGE_START"),
    ISSUE_STAGE_END("ISSUE_STAGE_END"),
    PLAN_STAGE_START("PLAN_STAGE_START"),
    ISSUE_CLOSED("ISSUE_CLOSED"),
    ISSUE_FIRST_ADDED_TO_BOARD("ISSUE_FIRST_ADDED_TO_BOARD"),
    ISSUE_FIRST_ASSOCIATED_WITH_MILESTONE("ISSUE_FIRST_ASSOCIATED_WITH_MILESTONE"),
    ISSUE_LAST_EDITED("ISSUE_LAST_EDITED"),
    ISSUE_LABEL_ADDED("ISSUE_LABEL_ADDED"),
    ISSUE_LABEL_REMOVED("ISSUE_LABEL_REMOVED"),
    ISSUE_FIRST_ASSIGNED_AT("ISSUE_FIRST_ASSIGNED_AT"),
    ISSUE_FIRST_ADDED_TO_ITERATION("ISSUE_FIRST_ADDED_TO_ITERATION"),
    MERGE_REQUEST_CLOSED("MERGE_REQUEST_CLOSED"),
    MERGE_REQUEST_LAST_EDITED("MERGE_REQUEST_LAST_EDITED"),
    MERGE_REQUEST_LABEL_ADDED("MERGE_REQUEST_LABEL_ADDED"),
    MERGE_REQUEST_LABEL_REMOVED("MERGE_REQUEST_LABEL_REMOVED"),
    MERGE_REQUEST_FIRST_COMMIT_AT("MERGE_REQUEST_FIRST_COMMIT_AT"),
    MERGE_REQUEST_FIRST_ASSIGNED_AT("MERGE_REQUEST_FIRST_ASSIGNED_AT"),
    MERGE_REQUEST_REVIEWER_FIRST_ASSIGNED("MERGE_REQUEST_REVIEWER_FIRST_ASSIGNED"),
    MERGE_REQUEST_LAST_APPROVED_AT("MERGE_REQUEST_LAST_APPROVED_AT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabValueStreamStageEvent> VALUE_INDEX =
            EnumUtils.index(GitLabValueStreamStageEvent.class, constant -> constant.value);

    private final String value;

    GitLabValueStreamStageEvent(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabValueStreamStageEvent of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
