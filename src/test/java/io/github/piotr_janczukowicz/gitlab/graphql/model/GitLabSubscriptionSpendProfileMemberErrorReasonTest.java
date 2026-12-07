package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSubscriptionSpendProfileMemberErrorReasonTest
        extends AbstractOpenStringEnumTest<GitLabSubscriptionSpendProfileMemberErrorReason> {

    GitLabSubscriptionSpendProfileMemberErrorReasonTest() {
        super(
                GitLabSubscriptionSpendProfileMemberErrorReason.class,
                GitLabSubscriptionSpendProfileMemberErrorReason::of,
                GitLabSubscriptionSpendProfileMemberErrorReason::value,
                "unknown-value",
                GitLabSubscriptionSpendProfileMemberErrorReason.UNRECOGNIZED);
    }
}
