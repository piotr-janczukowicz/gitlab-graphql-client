package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMergeStrategyEnum {
    MERGE_TRAIN("MERGE_TRAIN"),
    ADD_TO_MERGE_TRAIN_WHEN_CHECKS_PASS("ADD_TO_MERGE_TRAIN_WHEN_CHECKS_PASS"),
    MERGE_WHEN_CHECKS_PASS("MERGE_WHEN_CHECKS_PASS");

    private static final EnumUtils.ValueIndex<GitLabMergeStrategyEnum> VALUE_INDEX =
            EnumUtils.index(GitLabMergeStrategyEnum.class, GitLabMergeStrategyEnum::value);

    private final String value;

    GitLabMergeStrategyEnum(final String value) {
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
    public static GitLabMergeStrategyEnum of(final String value) {
        return VALUE_INDEX.require(value, "merge strategy enum");
    }
}
