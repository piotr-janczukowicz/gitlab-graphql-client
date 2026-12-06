package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiGovernanceAgentClassTest extends AbstractClosedStringEnumTest<GitLabAiGovernanceAgentClass> {

    GitLabAiGovernanceAgentClassTest() {
        super(
                GitLabAiGovernanceAgentClass.class,
                GitLabAiGovernanceAgentClass::of,
                GitLabAiGovernanceAgentClass::value,
                "unknown-value");
    }
}
