package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabApprovalRuleBlockageReasonKindTest
        extends AbstractOpenStringEnumTest<GitLabApprovalRuleBlockageReasonKind> {

    GitLabApprovalRuleBlockageReasonKindTest() {
        super(
                GitLabApprovalRuleBlockageReasonKind.class,
                GitLabApprovalRuleBlockageReasonKind::of,
                GitLabApprovalRuleBlockageReasonKind::value,
                "unknown-value",
                GitLabApprovalRuleBlockageReasonKind.UNRECOGNIZED);
    }
}
