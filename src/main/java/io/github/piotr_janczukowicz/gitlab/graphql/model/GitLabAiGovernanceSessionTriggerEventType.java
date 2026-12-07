package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiGovernanceSessionTriggerEventType {
    MENTION("MENTION"),
    ASSIGN("ASSIGN"),
    ASSIGN_REVIEWER("ASSIGN_REVIEWER"),
    PIPELINE_HOOKS("PIPELINE_HOOKS"),
    MERGE_REQUEST_READY("MERGE_REQUEST_READY"),
    MERGE_REQUEST_CODE_CONFLICT("MERGE_REQUEST_CODE_CONFLICT"),
    MERGE_REQUEST("MERGE_REQUEST"),
    WORK_ITEM("WORK_ITEM"),
    COMMIT_TO_DEFAULT_BRANCH("COMMIT_TO_DEFAULT_BRANCH"),
    @Experimental
    SCHEDULED("SCHEDULED"),
    @Experimental
    SECURITY_POLICY("SECURITY_POLICY"),
    MERGE_REQUEST_HOOKS("MERGE_REQUEST_HOOKS"),
    ISSUE_HOOKS("ISSUE_HOOKS"),
    NOTE_HOOKS("NOTE_HOOKS"),
    WIKI_PAGE_HOOKS("WIKI_PAGE_HOOKS"),
    NONE("NONE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiGovernanceSessionTriggerEventType> VALUE_INDEX =
            EnumUtils.index(GitLabAiGovernanceSessionTriggerEventType.class, constant -> constant.value);

    private final String value;

    GitLabAiGovernanceSessionTriggerEventType(final String value) {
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
    public static GitLabAiGovernanceSessionTriggerEventType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
