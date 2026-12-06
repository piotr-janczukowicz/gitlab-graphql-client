package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMemberApprovalStatusTypeTest extends AbstractClosedStringEnumTest<GitLabMemberApprovalStatusType> {

    GitLabMemberApprovalStatusTypeTest() {
        super(
                GitLabMemberApprovalStatusType.class,
                GitLabMemberApprovalStatusType::of,
                GitLabMemberApprovalStatusType::value,
                "unknown-value");
    }
}
