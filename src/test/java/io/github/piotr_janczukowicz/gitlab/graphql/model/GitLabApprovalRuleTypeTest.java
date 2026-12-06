package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabApprovalRuleTypeTest extends AbstractOpenStringEnumTest<GitLabApprovalRuleType> {

    GitLabApprovalRuleTypeTest() {
        super(
                GitLabApprovalRuleType.class,
                GitLabApprovalRuleType::of,
                GitLabApprovalRuleType::value,
                "unknown-value",
                GitLabApprovalRuleType.UNRECOGNIZED);
    }
}
