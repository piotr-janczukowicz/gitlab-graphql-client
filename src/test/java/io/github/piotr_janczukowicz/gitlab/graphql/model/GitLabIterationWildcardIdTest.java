package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIterationWildcardIdTest extends AbstractClosedStringEnumTest<GitLabIterationWildcardId> {

    GitLabIterationWildcardIdTest() {
        super(
                GitLabIterationWildcardId.class,
                GitLabIterationWildcardId::of,
                GitLabIterationWildcardId::value,
                "unknown-value");
    }
}
