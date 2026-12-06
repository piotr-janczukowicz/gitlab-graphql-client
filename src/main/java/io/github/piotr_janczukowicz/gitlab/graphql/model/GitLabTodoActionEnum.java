package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTodoActionEnum {
    ASSIGNED("assigned"),
    REVIEW_REQUESTED("review_requested"),
    MENTIONED("mentioned"),
    BUILD_FAILED("build_failed"),
    MARKED("marked"),
    APPROVAL_REQUIRED("approval_required"),
    UNMERGEABLE("unmergeable"),
    DIRECTLY_ADDRESSED("directly_addressed"),
    MEMBER_ACCESS_REQUESTED("member_access_requested"),
    REVIEW_SUBMITTED("review_submitted"),
    REVIEW_APPROVED("review_approved"),
    REVIEW_CHANGES_REQUESTED("review_changes_requested"),
    SSH_KEY_EXPIRED("ssh_key_expired"),
    SSH_KEY_EXPIRING_SOON("ssh_key_expiring_soon"),
    TRANSFER_FAILED("transfer_failed"),
    MERGE_TRAIN_REMOVED("merge_train_removed"),
    OKR_CHECKIN_REQUESTED("okr_checkin_requested"),
    ADDED_APPROVER("added_approver"),
    DUO_PRO_ACCESS_GRANTED("duo_pro_access_granted"),
    DUO_ENTERPRISE_ACCESS_GRANTED("duo_enterprise_access_granted"),
    DUO_CORE_ACCESS_GRANTED("duo_core_access_granted"),
    DUO_WORKFLOW_INPUT_REQUIRED("duo_workflow_input_required"),
    ORBIT_ACCESS_GRANTED("orbit_access_granted"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabTodoActionEnum> VALUE_INDEX =
            EnumUtils.index(GitLabTodoActionEnum.class, constant -> constant.value);

    private final String value;

    GitLabTodoActionEnum(final String value) {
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
    public static GitLabTodoActionEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
