package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrbitAccessReason {
    @Experimental
    FREE_PLAN("FREE_PLAN"),
    @Experimental
    NO_LICENSE("NO_LICENSE"),
    @Experimental
    NO_ACCESS("NO_ACCESS"),
    @Experimental
    TRIAL_EXPIRED("TRIAL_EXPIRED"),
    @Experimental
    CREDITS_EXHAUSTED("CREDITS_EXHAUSTED"),
    @Experimental
    PLAN("PLAN"),
    @Experimental
    PROMO_ADD_ON("PROMO_ADD_ON"),
    @Experimental
    BETA("BETA"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabOrbitAccessReason> VALUE_INDEX =
            EnumUtils.index(GitLabOrbitAccessReason.class, GitLabOrbitAccessReason::value);

    private final String value;

    GitLabOrbitAccessReason(final String value) {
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
    public static GitLabOrbitAccessReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
