package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCodeFlowNodeTypeTest extends AbstractOpenStringEnumTest<GitLabCodeFlowNodeType> {

    GitLabCodeFlowNodeTypeTest() {
        super(
                GitLabCodeFlowNodeType.class,
                GitLabCodeFlowNodeType::of,
                GitLabCodeFlowNodeType::value,
                "unknown-value",
                GitLabCodeFlowNodeType.UNRECOGNIZED);
    }
}
