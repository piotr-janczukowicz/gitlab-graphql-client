package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabEpicWildcardIdTest extends AbstractClosedStringEnumTest<GitLabEpicWildcardId> {

    GitLabEpicWildcardIdTest() {
        super(GitLabEpicWildcardId.class, GitLabEpicWildcardId::of, GitLabEpicWildcardId::value, "unknown-value");
    }
}
