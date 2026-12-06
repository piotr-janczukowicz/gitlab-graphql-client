package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabApprovalReportType {
    SCAN_FINDING("SCAN_FINDING"),
    LICENSE_SCANNING("LICENSE_SCANNING"),
    ANY_MERGE_REQUEST("ANY_MERGE_REQUEST"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabApprovalReportType> VALUE_INDEX =
            EnumUtils.index(GitLabApprovalReportType.class, GitLabApprovalReportType::value);

    private final String value;

    GitLabApprovalReportType(final String value) {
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
    public static GitLabApprovalReportType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
