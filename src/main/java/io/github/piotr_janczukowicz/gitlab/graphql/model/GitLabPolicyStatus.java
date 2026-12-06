package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabPolicyStatus {
    SCHEDULED("SCHEDULED"),
    RUNNING("RUNNING"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPolicyStatus> VALUE_INDEX =
            EnumUtils.index(GitLabPolicyStatus.class, GitLabPolicyStatus::value);

    private final String value;

    GitLabPolicyStatus(final String value) {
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
    public static GitLabPolicyStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
