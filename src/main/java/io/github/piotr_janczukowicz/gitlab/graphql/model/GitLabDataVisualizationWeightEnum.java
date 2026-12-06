package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDataVisualizationWeightEnum {
    WEIGHT_50("WEIGHT_50"),
    WEIGHT_100("WEIGHT_100"),
    WEIGHT_200("WEIGHT_200"),
    WEIGHT_300("WEIGHT_300"),
    WEIGHT_400("WEIGHT_400"),
    WEIGHT_500("WEIGHT_500"),
    WEIGHT_600("WEIGHT_600"),
    WEIGHT_700("WEIGHT_700"),
    WEIGHT_800("WEIGHT_800"),
    WEIGHT_900("WEIGHT_900"),
    WEIGHT_950("WEIGHT_950");

    private static final EnumUtils.ValueIndex<GitLabDataVisualizationWeightEnum> VALUE_INDEX =
            EnumUtils.index(GitLabDataVisualizationWeightEnum.class, GitLabDataVisualizationWeightEnum::value);

    private final String value;

    GitLabDataVisualizationWeightEnum(final String value) {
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
    public static GitLabDataVisualizationWeightEnum of(final String value) {
        return VALUE_INDEX.require(value, "data visualization weight enum");
    }
}
