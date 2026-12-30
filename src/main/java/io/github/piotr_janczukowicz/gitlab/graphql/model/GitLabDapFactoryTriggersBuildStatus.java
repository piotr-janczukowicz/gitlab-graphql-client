package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDapFactoryTriggersBuildStatus {
    APPLIED("APPLIED"),
    PARTIAL("PARTIAL"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDapFactoryTriggersBuildStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDapFactoryTriggersBuildStatus.class, GitLabDapFactoryTriggersBuildStatus::value);

    private final String value;

    GitLabDapFactoryTriggersBuildStatus(final String value) {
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
    public static GitLabDapFactoryTriggersBuildStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
