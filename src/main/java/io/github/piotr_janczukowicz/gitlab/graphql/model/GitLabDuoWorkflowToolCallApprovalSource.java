package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDuoWorkflowToolCallApprovalSource {
    @Experimental
    USER_EXPLICIT("USER_EXPLICIT"),
    @Experimental
    PRETOOLUSE_HOOK("PRETOOLUSE_HOOK"),
    @Experimental
    AUTO_MODE("AUTO_MODE"),
    @Experimental
    PREAPPROVED_CONFIG("PREAPPROVED_CONFIG");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowToolCallApprovalSource> VALUE_INDEX = EnumUtils.index(
            GitLabDuoWorkflowToolCallApprovalSource.class, GitLabDuoWorkflowToolCallApprovalSource::value);

    private final String value;

    GitLabDuoWorkflowToolCallApprovalSource(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabDuoWorkflowToolCallApprovalSource of(final String value) {
        return VALUE_INDEX.require(value, "duo workflow tool call approval source");
    }
}
