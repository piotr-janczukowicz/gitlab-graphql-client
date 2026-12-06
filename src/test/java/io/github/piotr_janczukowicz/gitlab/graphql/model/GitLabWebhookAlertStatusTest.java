package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWebhookAlertStatusTest extends AbstractOpenStringEnumTest<GitLabWebhookAlertStatus> {

    GitLabWebhookAlertStatusTest() {
        super(
                GitLabWebhookAlertStatus.class,
                GitLabWebhookAlertStatus::of,
                GitLabWebhookAlertStatus::value,
                "unknown-value",
                GitLabWebhookAlertStatus.UNRECOGNIZED);
    }
}
