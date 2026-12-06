package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDuoLicensedFeature {
    AGENTIC_CHAT("AGENTIC_CHAT"),
    AI_CATALOG("AI_CATALOG"),
    AI_FEATURES("AI_FEATURES");

    private static final EnumUtils.ValueIndex<GitLabDuoLicensedFeature> VALUE_INDEX =
            EnumUtils.index(GitLabDuoLicensedFeature.class, GitLabDuoLicensedFeature::value);

    private final String value;

    GitLabDuoLicensedFeature(final String value) {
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
    public static GitLabDuoLicensedFeature of(final String value) {
        return VALUE_INDEX.require(value, "duo licensed feature");
    }
}
