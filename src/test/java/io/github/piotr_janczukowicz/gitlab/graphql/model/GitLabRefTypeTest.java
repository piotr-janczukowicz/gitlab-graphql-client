package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabRefTypeTest extends AbstractClosedStringEnumTest<GitLabRefType> {

    GitLabRefTypeTest() {
        super(GitLabRefType.class, GitLabRefType::of, GitLabRefType::value, "unknown-value");
    }
}
