package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAgentTokenStatusTest extends AbstractOpenStringEnumTest<GitLabAgentTokenStatus> {

    GitLabAgentTokenStatusTest() {
        super(
                GitLabAgentTokenStatus.class,
                GitLabAgentTokenStatus::of,
                GitLabAgentTokenStatus::value,
                "unknown-value",
                GitLabAgentTokenStatus.UNRECOGNIZED);
    }
}
