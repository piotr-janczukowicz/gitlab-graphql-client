package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiJobTokenScopePolicies {
    READ_BADGES("READ_BADGES"),
    ADMIN_BADGES("ADMIN_BADGES"),
    READ_DEPLOYMENTS("READ_DEPLOYMENTS"),
    ADMIN_DEPLOYMENTS("ADMIN_DEPLOYMENTS"),
    READ_ENVIRONMENTS("READ_ENVIRONMENTS"),
    ADMIN_ENVIRONMENTS("ADMIN_ENVIRONMENTS"),
    READ_JOBS("READ_JOBS"),
    ADMIN_JOBS("ADMIN_JOBS"),
    READ_MERGE_REQUESTS("READ_MERGE_REQUESTS"),
    READ_PACKAGES("READ_PACKAGES"),
    ADMIN_PACKAGES("ADMIN_PACKAGES"),
    READ_PIPELINES("READ_PIPELINES"),
    ADMIN_PIPELINES("ADMIN_PIPELINES"),
    READ_RELEASES("READ_RELEASES"),
    ADMIN_RELEASES("ADMIN_RELEASES"),
    READ_REPOSITORIES("READ_REPOSITORIES"),
    ADMIN_REPOSITORIES("ADMIN_REPOSITORIES"),
    READ_SECURE_FILES("READ_SECURE_FILES"),
    ADMIN_SECURE_FILES("ADMIN_SECURE_FILES"),
    READ_TERRAFORM_STATE("READ_TERRAFORM_STATE"),
    ADMIN_TERRAFORM_STATE("ADMIN_TERRAFORM_STATE"),
    READ_WORK_ITEMS("READ_WORK_ITEMS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiJobTokenScopePolicies> VALUE_INDEX =
            EnumUtils.index(GitLabCiJobTokenScopePolicies.class, constant -> constant.value);

    private final String value;

    GitLabCiJobTokenScopePolicies(final String value) {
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
    public static GitLabCiJobTokenScopePolicies of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
