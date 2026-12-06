package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabValueStreamStageItemSort {
    DURATION_ASC("DURATION_ASC"),
    DURATION_DESC("DURATION_DESC"),
    END_EVENT_ASC("END_EVENT_ASC"),
    END_EVENT_DESC("END_EVENT_DESC");

    private static final EnumUtils.ValueIndex<GitLabValueStreamStageItemSort> VALUE_INDEX =
            EnumUtils.index(GitLabValueStreamStageItemSort.class, GitLabValueStreamStageItemSort::value);

    private final String value;

    GitLabValueStreamStageItemSort(final String value) {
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
    public static GitLabValueStreamStageItemSort of(final String value) {
        return VALUE_INDEX.require(value, "value stream stage item sort");
    }
}
