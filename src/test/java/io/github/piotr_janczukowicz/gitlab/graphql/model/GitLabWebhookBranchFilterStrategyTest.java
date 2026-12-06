package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookBranchFilterStrategyTest extends AbstractOpenStringEnumTest<GitLabWebhookBranchFilterStrategy> {

    GitLabWebhookBranchFilterStrategyTest() {
        super(
                GitLabWebhookBranchFilterStrategy.class,
                GitLabWebhookBranchFilterStrategy::of,
                GitLabWebhookBranchFilterStrategy::value,
                "unknown-value",
                GitLabWebhookBranchFilterStrategy.UNRECOGNIZED);
    }
}
