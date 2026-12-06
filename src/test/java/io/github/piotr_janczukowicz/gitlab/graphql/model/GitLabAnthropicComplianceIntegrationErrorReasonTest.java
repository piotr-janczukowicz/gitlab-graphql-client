package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAnthropicComplianceIntegrationErrorReasonTest
        extends AbstractOpenStringEnumTest<GitLabAnthropicComplianceIntegrationErrorReason> {

    GitLabAnthropicComplianceIntegrationErrorReasonTest() {
        super(
                GitLabAnthropicComplianceIntegrationErrorReason.class,
                GitLabAnthropicComplianceIntegrationErrorReason::of,
                GitLabAnthropicComplianceIntegrationErrorReason::value,
                "unknown-value",
                GitLabAnthropicComplianceIntegrationErrorReason.UNRECOGNIZED);
    }
}
