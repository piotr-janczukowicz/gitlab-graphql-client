package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabApprovalRuleType {
    REGULAR("REGULAR"),
    CODE_OWNER("CODE_OWNER"),
    REPORT_APPROVER("REPORT_APPROVER"),
    ANY_APPROVER("ANY_APPROVER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabApprovalRuleType> VALUE_INDEX =
            EnumUtils.index(GitLabApprovalRuleType.class, GitLabApprovalRuleType::value);

    private final String value;

    GitLabApprovalRuleType(final String value) {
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
    public static GitLabApprovalRuleType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
