package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPolicyTypeTest extends AbstractClosedStringEnumTest<GitLabPolicyType> {

    GitLabPolicyTypeTest() {
        super(GitLabPolicyType.class, GitLabPolicyType::of, GitLabPolicyType::value, "unknown-value");
    }
}
