package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWeightWildcardIdTest extends AbstractClosedStringEnumTest<GitLabWeightWildcardId> {

    GitLabWeightWildcardIdTest() {
        super(GitLabWeightWildcardId.class, GitLabWeightWildcardId::of, GitLabWeightWildcardId::value, "unknown-value");
    }
}
