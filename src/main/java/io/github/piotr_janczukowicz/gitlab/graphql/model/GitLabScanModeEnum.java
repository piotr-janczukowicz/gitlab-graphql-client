package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabScanModeEnum {
    ALL("ALL"),
    FULL("FULL"),
    PARTIAL("PARTIAL");

    private static final EnumUtils.ValueIndex<GitLabScanModeEnum> VALUE_INDEX =
            EnumUtils.index(GitLabScanModeEnum.class, GitLabScanModeEnum::value);

    private final String value;

    GitLabScanModeEnum(final String value) {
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
    public static GitLabScanModeEnum of(final String value) {
        return VALUE_INDEX.require(value, "scan mode enum");
    }
}
