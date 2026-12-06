package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDismissalTypeTest extends AbstractClosedStringEnumTest<GitLabDismissalType> {

    GitLabDismissalTypeTest() {
        super(GitLabDismissalType.class, GitLabDismissalType::of, GitLabDismissalType::value, "unknown-value");
    }
}
