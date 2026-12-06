package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabScanProfileStatus {
    NOT_CONFIGURED("NOT_CONFIGURED"),
    PENDING("PENDING"),
    ACTIVE("ACTIVE"),
    WARNING("WARNING"),
    FAILED("FAILED"),
    STALE("STALE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabScanProfileStatus> VALUE_INDEX =
            EnumUtils.index(GitLabScanProfileStatus.class, GitLabScanProfileStatus::value);

    private final String value;

    GitLabScanProfileStatus(final String value) {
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
    public static GitLabScanProfileStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
