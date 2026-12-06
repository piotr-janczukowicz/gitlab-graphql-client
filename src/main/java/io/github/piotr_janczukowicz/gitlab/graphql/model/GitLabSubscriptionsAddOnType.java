package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSubscriptionsAddOnType {
    @Experimental
    DUO_CORE("DUO_CORE"),
    CODE_SUGGESTIONS("CODE_SUGGESTIONS"),
    DUO_ENTERPRISE("DUO_ENTERPRISE"),
    DUO_AMAZON_Q("DUO_AMAZON_Q");

    private static final EnumUtils.ValueIndex<GitLabSubscriptionsAddOnType> VALUE_INDEX =
            EnumUtils.index(GitLabSubscriptionsAddOnType.class, GitLabSubscriptionsAddOnType::value);

    private final String value;

    GitLabSubscriptionsAddOnType(final String value) {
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
    public static GitLabSubscriptionsAddOnType of(final String value) {
        return VALUE_INDEX.require(value, "subscriptions add on type");
    }
}
