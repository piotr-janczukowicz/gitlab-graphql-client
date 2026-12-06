package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSortableAnalyzerType {
    SAST("SAST"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    SECRET_DETECTION("SECRET_DETECTION");

    private static final EnumUtils.ValueIndex<GitLabSortableAnalyzerType> VALUE_INDEX =
            EnumUtils.index(GitLabSortableAnalyzerType.class, GitLabSortableAnalyzerType::value);

    private final String value;

    GitLabSortableAnalyzerType(final String value) {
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
    public static GitLabSortableAnalyzerType of(final String value) {
        return VALUE_INDEX.require(value, "sortable analyzer type");
    }
}
