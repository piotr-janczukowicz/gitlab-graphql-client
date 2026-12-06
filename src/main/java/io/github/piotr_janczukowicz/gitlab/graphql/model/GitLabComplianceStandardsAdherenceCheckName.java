package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabComplianceStandardsAdherenceCheckName {
    PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR("PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR"),
    PREVENT_APPROVAL_BY_MERGE_REQUEST_COMMITTERS("PREVENT_APPROVAL_BY_MERGE_REQUEST_COMMITTERS"),
    AT_LEAST_TWO_APPROVALS("AT_LEAST_TWO_APPROVALS"),
    AT_LEAST_ONE_NON_AUTHOR_APPROVAL("AT_LEAST_ONE_NON_AUTHOR_APPROVAL"),
    SAST("SAST"),
    DAST("DAST"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabComplianceStandardsAdherenceCheckName> VALUE_INDEX =
            EnumUtils.index(GitLabComplianceStandardsAdherenceCheckName.class, constant -> constant.value);

    private final String value;

    GitLabComplianceStandardsAdherenceCheckName(final String value) {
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
    public static GitLabComplianceStandardsAdherenceCheckName of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
