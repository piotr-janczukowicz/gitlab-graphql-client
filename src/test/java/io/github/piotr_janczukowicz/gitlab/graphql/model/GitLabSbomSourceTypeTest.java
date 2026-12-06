package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSbomSourceTypeTest extends AbstractClosedStringEnumTest<GitLabSbomSourceType> {

    GitLabSbomSourceTypeTest() {
        super(GitLabSbomSourceType.class, GitLabSbomSourceType::of, GitLabSbomSourceType::value, "unknown-value");
    }
}
