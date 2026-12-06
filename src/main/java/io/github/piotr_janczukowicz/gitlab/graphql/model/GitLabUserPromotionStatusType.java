package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabUserPromotionStatusType {
    SUCCESS("SUCCESS"),
    PARTIAL_SUCCESS("PARTIAL_SUCCESS"),
    FAILED("FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabUserPromotionStatusType> VALUE_INDEX =
            EnumUtils.index(GitLabUserPromotionStatusType.class, GitLabUserPromotionStatusType::value);

    private final String value;

    GitLabUserPromotionStatusType(final String value) {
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
    public static GitLabUserPromotionStatusType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
