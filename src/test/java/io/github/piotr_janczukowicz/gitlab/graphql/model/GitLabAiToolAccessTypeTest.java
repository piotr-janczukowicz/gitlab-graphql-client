package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiToolAccessTypeTest extends AbstractClosedStringEnumTest<GitLabAiToolAccessType> {

    GitLabAiToolAccessTypeTest() {
        super(GitLabAiToolAccessType.class, GitLabAiToolAccessType::of, GitLabAiToolAccessType::value, "unknown-value");
    }
}
