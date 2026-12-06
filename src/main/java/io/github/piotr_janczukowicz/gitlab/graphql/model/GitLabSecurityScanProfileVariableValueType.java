package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecurityScanProfileVariableValueType {
    @Experimental
    BOOLEAN("BOOLEAN"),
    @Experimental
    ENUM("ENUM"),
    @Experimental
    INTEGER("INTEGER"),
    @Experimental
    MULTI_SELECT("MULTI_SELECT"),
    @Experimental
    STRING("STRING"),
    @Experimental
    STRING_LIST("STRING_LIST"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecurityScanProfileVariableValueType> VALUE_INDEX = EnumUtils.index(
            GitLabSecurityScanProfileVariableValueType.class, GitLabSecurityScanProfileVariableValueType::value);

    private final String value;

    GitLabSecurityScanProfileVariableValueType(final String value) {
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
    public static GitLabSecurityScanProfileVariableValueType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
