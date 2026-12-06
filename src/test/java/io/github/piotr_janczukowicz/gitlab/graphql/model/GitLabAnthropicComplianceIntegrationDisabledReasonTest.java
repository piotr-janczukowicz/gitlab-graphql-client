package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAnthropicComplianceIntegrationDisabledReasonTest
        extends AbstractOpenStringEnumTest<GitLabAnthropicComplianceIntegrationDisabledReason> {

    GitLabAnthropicComplianceIntegrationDisabledReasonTest() {
        super(
                GitLabAnthropicComplianceIntegrationDisabledReason.class,
                GitLabAnthropicComplianceIntegrationDisabledReason::of,
                GitLabAnthropicComplianceIntegrationDisabledReason::value,
                "unknown-value",
                GitLabAnthropicComplianceIntegrationDisabledReason.UNRECOGNIZED);
    }
}
